package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/FontResourcesParserCompat;
public class FontResourcesParserCompat {

    // --- Static Fields ---
    private static final int DEFAULT_TIMEOUT_MILLIS;
    public static final int FETCH_STRATEGY_ASYNC;
    public static final int FETCH_STRATEGY_BLOCKING;
    public static final int INFINITE_TIMEOUT_VALUE;
    private static final int ITALIC;
    private static final int NORMAL_WEIGHT;

    private void FontResourcesParserCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static int getType(android.content.res.TypedArray p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.res.TypedArray.getType -> int
        result = android.content.res.TypedArray.getType(v2, v3);
        v0 = result;
        return v0;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v2, v3, v0);
        v1 = v0.type; // int
        return v1;
    }

    public static androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry parse(org.xmlpull.v1.XmlPullParser p0, android.content.res.Resources p1) {
        v3 = p0;
        v4 = p1;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v3);
        v0 = result;
        v1 = v0;
        v2 = 2;
        if (v0 == v2) goto L_0020;
        v0 = 1;
        if (v1 == v0) goto L_0020;
        goto L_0008;
        if (v1 != v2) goto L_002e;
        // static: androidx.core.content.res.FontResourcesParserCompat.readFamilies -> androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry
        result = androidx.core.content.res.FontResourcesParserCompat.readFamilies(v3, v4);
        v0 = result;
        return v0;
        v0 = new org.xmlpull.v1.XmlPullParserException();
        v2 = "No start tag found";
        v0 = /* new org.xmlpull.v1.XmlPullParserException(v2); */ org.xmlpull.v1.XmlPullParserException.<init>(v0, v2);
        throw v0;
    }

    public static java.util.List readCerts(android.content.res.Resources p0, int p1) {
        v6 = p0;
        v7 = p1;
        if (v7 != null) goto L_0016;
        // static: java.util.Collections.emptyList -> java.util.List
        result = java.util.Collections.emptyList();
        v0 = result;
        return v0;
        // virtual: android.content.res.Resources.obtainTypedArray -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainTypedArray(v6, v7);
        v0 = result;
        // virtual: android.content.res.TypedArray.length -> int
        result = android.content.res.TypedArray.length(v0);
        v1 = result;
        if (v1 != null) goto L_003a;
        // static: java.util.Collections.emptyList -> java.util.List
        result = java.util.Collections.emptyList();
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        return v1;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2 = 0;
        // static: androidx.core.content.res.FontResourcesParserCompat.getType -> int
        result = androidx.core.content.res.FontResourcesParserCompat.getType(v0, v2);
        v3 = result;
        v4 = 1;
        if (v3 != v4) goto L_008c;
        v3 = 0;
        // virtual: android.content.res.TypedArray.length -> int
        result = android.content.res.TypedArray.length(v0);
        v4 = result;
        if (v3 >= v4) goto L_008a;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v3, v2);
        v4 = result;
        if (v4 == null) goto L_0084;
        // virtual: android.content.res.Resources.getStringArray -> java.lang.String[]
        result = android.content.res.Resources.getStringArray(v6, v4);
        v5 = result;
        // static: androidx.core.content.res.FontResourcesParserCompat.toByteArrayList -> java.util.List
        result = androidx.core.content.res.FontResourcesParserCompat.toByteArrayList(v5);
        v5 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v5);
        v3 = v3 + 1;
        goto L_0056;
        goto L_00a2;
        // virtual: android.content.res.Resources.getStringArray -> java.lang.String[]
        result = android.content.res.Resources.getStringArray(v6, v7);
        v2 = result;
        // static: androidx.core.content.res.FontResourcesParserCompat.toByteArrayList -> java.util.List
        result = androidx.core.content.res.FontResourcesParserCompat.toByteArrayList(v2);
        v2 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v2);
        android.content.res.TypedArray.recycle(v0);
        return v1;
        v1 = exception;
        android.content.res.TypedArray.recycle(v0);
        throw v1;
    }

    private static androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry readFamilies(org.xmlpull.v1.XmlPullParser p0, android.content.res.Resources p1) {
        v3 = p0;
        v4 = p1;
        v0 = 2;
        v1 = 0;
        v2 = "font-family";
        org.xmlpull.v1.XmlPullParser.require(v3, v0, v1, v2);
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v3);
        v0 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v2);
        v2 = result;
        if (v2 == null) goto L_0036;
        // static: androidx.core.content.res.FontResourcesParserCompat.readFamily -> androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry
        result = androidx.core.content.res.FontResourcesParserCompat.readFamily(v3, v4);
        v1 = result;
        return v1;
        androidx.core.content.res.FontResourcesParserCompat.skip(v3);
        return v1;
    }

    private static androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry readFamily(org.xmlpull.v1.XmlPullParser p0, android.content.res.Resources p1) {
        v12 = p0;
        v13 = p1;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v12);
        v0 = result;
        v1 = androidx.core.R$styleable.FontFamily; // static int[]
        // virtual: android.content.res.Resources.obtainAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainAttributes(v13, v0, v1);
        v1 = result;
        v2 = androidx.core.R$styleable.FontFamily_fontProviderAuthority; // static int
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v2);
        v2 = result;
        v3 = androidx.core.R$styleable.FontFamily_fontProviderPackage; // static int
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v3);
        v3 = result;
        v4 = androidx.core.R$styleable.FontFamily_fontProviderQuery; // static int
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v4);
        v4 = result;
        v5 = androidx.core.R$styleable.FontFamily_fontProviderCerts; // static int
        v6 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v5, v6);
        v5 = result;
        v6 = androidx.core.R$styleable.FontFamily_fontProviderFetchStrategy; // static int
        v7 = 1;
        // virtual: android.content.res.TypedArray.getInteger -> int
        result = android.content.res.TypedArray.getInteger(v1, v6, v7);
        v6 = result;
        v7 = androidx.core.R$styleable.FontFamily_fontProviderFetchTimeout; // static int
        v8 = 500;
        // virtual: android.content.res.TypedArray.getInteger -> int
        result = android.content.res.TypedArray.getInteger(v1, v7, v8);
        v7 = result;
        android.content.res.TypedArray.recycle(v1);
        v8 = 3;
        if (v2 == null) goto L_00b2;
        if (v3 == null) goto L_00b2;
        if (v4 == null) goto L_00b2;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v12);
        v9 = result;
        if (v9 == v8) goto L_0094;
        androidx.core.content.res.FontResourcesParserCompat.skip(v12);
        goto L_0080;
        // static: androidx.core.content.res.FontResourcesParserCompat.readCerts -> java.util.List
        result = androidx.core.content.res.FontResourcesParserCompat.readCerts(v13, v5);
        v8 = result;
        v9 = new androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry();
        v10 = new androidx.core.provider.FontRequest();
        v10 = /* new androidx.core.provider.FontRequest(v2, v3, v4, v8); */ androidx.core.provider.FontRequest.<init>(v10, v2, v3, v4, v8);
        v9 = /* new androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry(v10, v6, v7); */ androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.<init>(v9, v10, v6, v7);
        return v9;
        v9 = new java.util.ArrayList();
        v9 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v9);
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v12);
        v10 = result;
        if (v10 == v8) goto L_010a;
        // interface: org.xmlpull.v1.XmlPullParser.getEventType -> int
        result = org.xmlpull.v1.XmlPullParser.getEventType(v12);
        v10 = result;
        v11 = 2;
        if (v10 == v11) goto L_00d8;
        goto L_00bc;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v12);
        v10 = result;
        v11 = "font";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v11);
        v11 = result;
        if (v11 == null) goto L_0102;
        // static: androidx.core.content.res.FontResourcesParserCompat.readFont -> androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry
        result = androidx.core.content.res.FontResourcesParserCompat.readFont(v12, v13);
        v11 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v9, v11);
        goto L_0108;
        androidx.core.content.res.FontResourcesParserCompat.skip(v12);
        goto L_00bc;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v9);
        v8 = result;
        if (v8 == null) goto L_011a;
        v8 = 0;
        return v8;
        v8 = new androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry();
        // interface: java.util.List.size -> int
        result = java.util.List.size(v9);
        v10 = result;
        v10 = new androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[v10];
        // interface: java.util.List.toArray -> java.lang.Object[]
        result = java.util.List.toArray(v9, v10);
        v10 = result;
        v10 = (androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[]) v0;
        v8 = /* new androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry(v10); */ androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.<init>(v8, v10);
        return v8;
    }

    private static androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry readFont(org.xmlpull.v1.XmlPullParser p0, android.content.res.Resources p1) {
        v21 = p0;
        v22 = p1;
        result = android.util.Xml.asAttributeSet(v21); // android.util.AttributeSet
        v0 = result;
        v1 = androidx.core.R$styleable.FontFamilyFont; // static int[]
        v2 = v22;
        // virtual: android.content.res.Resources.obtainAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainAttributes(v2, v0, v1);
        v1 = result;
        v3 = androidx.core.R$styleable.FontFamilyFont_fontWeight; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v3);
        v3 = result;
        if (v3 == null) goto L_0036;
        v3 = androidx.core.R$styleable.FontFamilyFont_fontWeight; // static int
        goto L_003a;
        v3 = androidx.core.R$styleable.FontFamilyFont_android_fontWeight; // static int
        v4 = 400;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v3, v4);
        v4 = result;
        v5 = androidx.core.R$styleable.FontFamilyFont_fontStyle; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v5);
        v5 = result;
        if (v5 == null) goto L_005c;
        v5 = androidx.core.R$styleable.FontFamilyFont_fontStyle; // static int
        goto L_0060;
        v5 = androidx.core.R$styleable.FontFamilyFont_android_fontStyle; // static int
        v12 = v5;
        v5 = 0;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v12, v5);
        v6 = result;
        v7 = 1;
        if (v7 != v6) goto L_0076;
        v8 = 1;
        goto L_0078;
        v8 = 0;
        v6 = androidx.core.R$styleable.FontFamilyFont_ttcIndex; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v6);
        v6 = result;
        if (v6 == null) goto L_008e;
        v6 = androidx.core.R$styleable.FontFamilyFont_ttcIndex; // static int
        goto L_0092;
        v6 = androidx.core.R$styleable.FontFamilyFont_android_ttcIndex; // static int
        v13 = v6;
        v6 = androidx.core.R$styleable.FontFamilyFont_fontVariationSettings; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v6);
        v6 = result;
        if (v6 == null) goto L_00aa;
        v6 = androidx.core.R$styleable.FontFamilyFont_fontVariationSettings; // static int
        goto L_00ae;
        v6 = androidx.core.R$styleable.FontFamilyFont_android_fontVariationSettings; // static int
        v14 = v6;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v14);
        v15 = result;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v13, v5);
        v16 = result;
        v6 = androidx.core.R$styleable.FontFamilyFont_font; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v6);
        v6 = result;
        if (v6 == null) goto L_00d6;
        v6 = androidx.core.R$styleable.FontFamilyFont_font; // static int
        goto L_00da;
        v6 = androidx.core.R$styleable.FontFamilyFont_android_font; // static int
        v11 = v6;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v11, v5);
        v17 = result;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v11);
        v18 = result;
        android.content.res.TypedArray.recycle(v1);
        result = org.xmlpull.v1.XmlPullParser.next(v21); // int
        v5 = result;
        v6 = 3;
        if (v5 == v6) goto L_0108;
        androidx.core.content.res.FontResourcesParserCompat.skip(v21);
        goto L_00f2;
        v19 = new androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry();
        v5 = v19;
        v6 = v18;
        v7 = v4;
        v9 = v15;
        v10 = v16;
        v20 = v11;
        v11 = v17;
        androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.<init>(v5, v6, v7, v8, v9, v10, v11);
        return v3;
    }

    private static void skip(org.xmlpull.v1.XmlPullParser p0) {
        v2 = p0;
        v0 = 1;
        if (v0 <= 0) goto L_0028;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v2);
        v1 = result;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0026;
        v0 = v0 + -1;
        goto L_0026;
        v0 = v0 + 1;
        goto L_0006;
        return;
        v0 = v2;
        v0 = v0;
        v0 = v0;
    }

    private static java.util.List toByteArrayList(java.lang.String[] p0) {
        v6 = p0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = v6.length;
        v2 = 0;
        v3 = 0;
        if (v3 >= v1) goto L_0030;
        v4 = v0[v6];
        // static: android.util.Base64.decode -> byte[]
        result = android.util.Base64.decode(v4, v2);
        v5 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v5);
        v3 = v3 + 1;
        goto L_0014;
        return v0;
    }

}
