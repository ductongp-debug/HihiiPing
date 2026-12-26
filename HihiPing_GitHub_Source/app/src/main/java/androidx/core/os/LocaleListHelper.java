package androidx.core.os;

// Decompiled from: Landroidx/core/os/LocaleListHelper;
final class LocaleListHelper {

    // --- Static Fields ---
    private static final java.util.Locale EN_LATN;
    private static final java.util.Locale LOCALE_AR_XB;
    private static final java.util.Locale LOCALE_EN_XA;
    private static final int NUM_PSEUDO_LOCALES;
    private static java.lang.String STRING_AR_XB;
    private static java.lang.String STRING_EN_XA;
    private static androidx.core.os.LocaleListHelper sDefaultAdjustedLocaleList;
    private static androidx.core.os.LocaleListHelper sDefaultLocaleList;
    private static final java.util.Locale[] sEmptyList;
    private static final androidx.core.os.LocaleListHelper sEmptyLocaleList;
    private static java.util.Locale sLastDefaultLocale;
    private static androidx.core.os.LocaleListHelper sLastExplicitlySetLocaleList;
    private static final java.lang.Object sLock;

    // --- Instance Fields ---
    private final java.util.Locale[] mList;
    private final java.lang.String mStringRepresentation;

    static {
        v0 = "ar-XB";
        androidx.core.os.LocaleListHelper.STRING_AR_XB = v0; // static java.lang.String
        v0 = "en-XA";
        androidx.core.os.LocaleListHelper.STRING_EN_XA = v0; // static java.lang.String
        v0 = 0;
        v1 = new java.util.Locale[v0];
        androidx.core.os.LocaleListHelper.sEmptyList = v1; // static java.util.Locale[]
        v1 = new androidx.core.os.LocaleListHelper();
        v0 = new java.util.Locale[v0];
        v1 = /* new androidx.core.os.LocaleListHelper(v0); */ androidx.core.os.LocaleListHelper.<init>(v1, v0);
        androidx.core.os.LocaleListHelper.sEmptyLocaleList = v1; // static androidx.core.os.LocaleListHelper
        v0 = new java.util.Locale();
        v1 = "en";
        v2 = "XA";
        v0 = /* new java.util.Locale(v1, v2); */ java.util.Locale.<init>(v0, v1, v2);
        androidx.core.os.LocaleListHelper.LOCALE_EN_XA = v0; // static java.util.Locale
        v0 = new java.util.Locale();
        v1 = "ar";
        v2 = "XB";
        v0 = /* new java.util.Locale(v1, v2); */ java.util.Locale.<init>(v0, v1, v2);
        androidx.core.os.LocaleListHelper.LOCALE_AR_XB = v0; // static java.util.Locale
        v0 = "en-Latn";
        // static: androidx.core.os.LocaleHelper.forLanguageTag -> java.util.Locale
        result = androidx.core.os.LocaleHelper.forLanguageTag(v0);
        v0 = result;
        androidx.core.os.LocaleListHelper.EN_LATN = v0; // static java.util.Locale
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.os.LocaleListHelper.sLock = v0; // static java.lang.Object
        v0 = 0;
        androidx.core.os.LocaleListHelper.sLastExplicitlySetLocaleList = v0; // static androidx.core.os.LocaleListHelper
        androidx.core.os.LocaleListHelper.sDefaultLocaleList = v0; // static androidx.core.os.LocaleListHelper
        androidx.core.os.LocaleListHelper.sDefaultAdjustedLocaleList = v0; // static androidx.core.os.LocaleListHelper
        androidx.core.os.LocaleListHelper.sLastDefaultLocale = v0; // static java.util.Locale
        return;
    }

     void LocaleListHelper(java.util.Locale p0, androidx.core.os.LocaleListHelper p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v7 = /* new java.lang.Object(); */ java.lang.Object.<init>(v7);
        if (v8 == null) goto L_0136;
        v0 = 0;
        if (v9 != null) goto L_0020;
        v1 = 0;
        goto L_0026;
        v1 = v9.mList; // java.util.Locale[]
        v1 = v1.length;
        v2 = -1;
        v3 = 0;
        if (v3 >= v1) goto L_004c;
        v4 = v9.mList; // java.util.Locale[]
        v4 = v0[v4];
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v8, v4);
        v4 = result;
        if (v4 == null) goto L_0046;
        v2 = v3;
        goto L_004c;
        v3 = v3 + 1;
        goto L_002a;
        v3 = -1;
        if (v2 != v3) goto L_0056;
        v4 = 1;
        goto L_0058;
        v4 = 0;
        v4 += v1;
        v5 = new java.util.Locale[v4];
        // virtual: java.util.Locale.clone -> java.lang.Object
        result = java.util.Locale.clone(v8);
        v6 = result;
        v6 = (java.util.Locale) v0;
        v0[v5] = v6;
        if (v2 != v3) goto L_009c;
        v0 = 0;
        if (v0 >= v1) goto L_009a;
        v3 = v0 + 1;
        v6 = v9.mList; // java.util.Locale[]
        v6 = v0[v6];
        // virtual: java.util.Locale.clone -> java.lang.Object
        result = java.util.Locale.clone(v6);
        v6 = result;
        v6 = (java.util.Locale) v0;
        v0[v5] = v6;
        v0 = v0 + 1;
        goto L_0074;
        goto L_00ea;
        v0 = 0;
        if (v0 >= v2) goto L_00c4;
        v3 = v0 + 1;
        v6 = v9.mList; // java.util.Locale[]
        v6 = v0[v6];
        // virtual: java.util.Locale.clone -> java.lang.Object
        result = java.util.Locale.clone(v6);
        v6 = result;
        v6 = (java.util.Locale) v0;
        v0[v5] = v6;
        v0 = v0 + 1;
        goto L_009e;
        v0 = v2 + 1;
        if (v0 >= v1) goto L_00ea;
        v3 = v9.mList; // java.util.Locale[]
        v3 = v0[v3];
        // virtual: java.util.Locale.clone -> java.lang.Object
        result = java.util.Locale.clone(v3);
        v3 = result;
        v3 = (java.util.Locale) v0;
        v0[v5] = v3;
        v0 = v0 + 1;
        goto L_00c8;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v3 = 0;
        if (v3 >= v4) goto L_0124;
        v6 = v0[v5];
        // static: androidx.core.os.LocaleHelper.toLanguageTag -> java.lang.String
        result = androidx.core.os.LocaleHelper.toLanguageTag(v6);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        v6 = v4 + -1;
        if (v3 >= v6) goto L_011e;
        v6 = 44;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        v3 = v3 + 1;
        goto L_00f6;
        v7.mList = v5; // java.util.Locale[]
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v3 = result;
        v7.mStringRepresentation = v3; // java.lang.String
        return;
        v0 = new java.lang.NullPointerException();
        v1 = "topLocale is null";
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

     void LocaleListHelper(java.util.Locale[] p0) {
        v8 = this;
        v9 = p0;
        v8 = /* new java.lang.Object(); */ java.lang.Object.<init>(v8);
        v0 = v9.length;
        if (v0 != null) goto L_0028;
        v0 = androidx.core.os.LocaleListHelper.sEmptyList; // static java.util.Locale[]
        v8.mList = v0; // java.util.Locale[]
        v0 = "";
        v8.mStringRepresentation = v0; // java.lang.String
        goto L_011e;
        v0 = v9.length;
        v0 = new java.util.Locale[v0];
        v1 = new java.util.HashSet();
        v1 = /* new java.util.HashSet(); */ java.util.HashSet.<init>(v1);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = 0;
        v4 = v9.length;
        if (v3 >= v4) goto L_010e;
        v4 = v0[v9];
        v5 = "list[";
        if (v4 == null) goto L_00d8;
        // virtual: java.util.HashSet.contains -> boolean
        result = java.util.HashSet.contains(v1, v4);
        v6 = result;
        if (v6 != null) goto L_00a2;
        // virtual: java.util.Locale.clone -> java.lang.Object
        result = java.util.Locale.clone(v4);
        v5 = result;
        v5 = (java.util.Locale) v0;
        v0[v0] = v5;
        // static: androidx.core.os.LocaleHelper.toLanguageTag -> java.lang.String
        result = androidx.core.os.LocaleHelper.toLanguageTag(v5);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        v6 = v9.length;
        v6 = v6 + -1;
        if (v3 >= v6) goto L_0096;
        v6 = 44;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.util.HashSet.add -> boolean
        result = java.util.HashSet.add(v1, v5);
        v3 = v3 + 1;
        goto L_0044;
        v6 = new java.lang.IllegalArgumentException();
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v3);
        v5 = "] is a repetition";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v5 = result;
        v6 = /* new java.lang.IllegalArgumentException(v5); */ java.lang.IllegalArgumentException.<init>(v6, v5);
        throw v6;
        v6 = new java.lang.NullPointerException();
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v3);
        v5 = "] is null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v5 = result;
        v6 = /* new java.lang.NullPointerException(v5); */ java.lang.NullPointerException.<init>(v6, v5);
        throw v6;
        v8.mList = v0; // java.util.Locale[]
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v3 = result;
        v8.mStringRepresentation = v3; // java.lang.String
        return;
    }

    private java.util.Locale computeFirstMatch(java.util.Collection p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // direct: androidx.core.os.LocaleListHelper.computeFirstMatchIndex -> int
        result = androidx.core.os.LocaleListHelper.computeFirstMatchIndex(v2, v3, v4);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_001e;
        v1 = 0;
        goto L_0026;
        v1 = v2.mList; // java.util.Locale[]
        v1 = v0[v1];
        return v1;
    }

    private int computeFirstMatchIndex(java.util.Collection p0, boolean p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = v6.mList; // java.util.Locale[]
        v1 = v0.length;
        v2 = 0;
        v3 = 1;
        if (v1 != v3) goto L_001c;
        return v2;
        v0 = v0.length;
        if (v0 != null) goto L_0026;
        v0 = -1;
        return v0;
        v0 = 2147483647;
        if (v8 == null) goto L_0048;
        v1 = androidx.core.os.LocaleListHelper.EN_LATN; // static java.util.Locale
        // direct: androidx.core.os.LocaleListHelper.findFirstMatchIndex -> int
        result = androidx.core.os.LocaleListHelper.findFirstMatchIndex(v6, v1);
        v1 = result;
        if (v1 != null) goto L_0042;
        return v2;
        if (v1 >= v0) goto L_0048;
        v0 = v1;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v7);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v3 = result;
        if (v3 == null) goto L_0086;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v3 = result;
        v3 = (java.lang.String) v0;
        // static: androidx.core.os.LocaleHelper.forLanguageTag -> java.util.Locale
        result = androidx.core.os.LocaleHelper.forLanguageTag(v3);
        v4 = result;
        // direct: androidx.core.os.LocaleListHelper.findFirstMatchIndex -> int
        result = androidx.core.os.LocaleListHelper.findFirstMatchIndex(v6, v4);
        v5 = result;
        if (v5 != null) goto L_007e;
        return v2;
        if (v5 >= v0) goto L_0084;
        v0 = v5;
        goto L_0050;
        v1 = 2147483647;
        if (v0 != v1) goto L_0092;
        return v2;
        return v0;
    }

    private int findFirstMatchIndex(java.util.Locale p0) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        v1 = v3.mList; // java.util.Locale[]
        v2 = v1.length;
        if (v0 >= v2) goto L_002c;
        v1 = v0[v1];
        // static: androidx.core.os.LocaleListHelper.matchScore -> int
        result = androidx.core.os.LocaleListHelper.matchScore(v4, v1);
        v1 = result;
        if (v1 <= 0) goto L_0026;
        return v0;
        v0 = v0 + 1;
        goto L_000a;
        v0 = 2147483647;
        return v0;
    }

    static androidx.core.os.LocaleListHelper forLanguageTags(java.lang.String p0) {
        v4 = p0;
        if (v4 == null) goto L_0056;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v4);
        v0 = result;
        if (v0 == null) goto L_0016;
        goto L_0056;
        v0 = -1;
        v1 = ",";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v4, v1, v0);
        v0 = result;
        v1 = v0.length;
        v1 = new java.util.Locale[v1];
        v2 = 0;
        v3 = v1.length;
        if (v2 >= v3) goto L_004a;
        v3 = v0[v0];
        // static: androidx.core.os.LocaleHelper.forLanguageTag -> java.util.Locale
        result = androidx.core.os.LocaleHelper.forLanguageTag(v3);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_002e;
        v2 = new androidx.core.os.LocaleListHelper();
        v2 = /* new androidx.core.os.LocaleListHelper(v1); */ androidx.core.os.LocaleListHelper.<init>(v2, v1);
        return v2;
        // static: androidx.core.os.LocaleListHelper.getEmptyLocaleList -> androidx.core.os.LocaleListHelper
        result = androidx.core.os.LocaleListHelper.getEmptyLocaleList();
        v0 = result;
        return v0;
    }

    static androidx.core.os.LocaleListHelper getAdjustedDefault() {
        // static: androidx.core.os.LocaleListHelper.getDefault -> androidx.core.os.LocaleListHelper
        result = androidx.core.os.LocaleListHelper.getDefault();
        v0 = androidx.core.os.LocaleListHelper.sLock; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.core.os.LocaleListHelper.sDefaultAdjustedLocaleList; // static androidx.core.os.LocaleListHelper
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    static androidx.core.os.LocaleListHelper getDefault() {
        // static: java.util.Locale.getDefault -> java.util.Locale
        result = java.util.Locale.getDefault();
        v0 = result;
        v1 = androidx.core.os.LocaleListHelper.sLock; // static java.lang.Object
        synchronized (v1) {
        v2 = androidx.core.os.LocaleListHelper.sLastDefaultLocale; // static java.util.Locale
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v0, v2);
        v2 = result;
        if (v2 != null) goto L_005e;
        androidx.core.os.LocaleListHelper.sLastDefaultLocale = v0; // static java.util.Locale
        v2 = androidx.core.os.LocaleListHelper.sDefaultLocaleList; // static androidx.core.os.LocaleListHelper
        if (v2 == null) goto L_0048;
        v3 = 0;
        // virtual: androidx.core.os.LocaleListHelper.get -> java.util.Locale
        result = androidx.core.os.LocaleListHelper.get(v2, v3);
        v2 = result;
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v0, v2);
        v2 = result;
        if (v2 == null) goto L_0048;
        v2 = androidx.core.os.LocaleListHelper.sDefaultLocaleList; // static androidx.core.os.LocaleListHelper
        } // end synchronized v1
        return v2;
        v2 = new androidx.core.os.LocaleListHelper();
        v3 = androidx.core.os.LocaleListHelper.sLastExplicitlySetLocaleList; // static androidx.core.os.LocaleListHelper
        v2 = /* new androidx.core.os.LocaleListHelper(v0, v3); */ androidx.core.os.LocaleListHelper.<init>(v2, v0, v3);
        androidx.core.os.LocaleListHelper.sDefaultLocaleList = v2; // static androidx.core.os.LocaleListHelper
        androidx.core.os.LocaleListHelper.sDefaultAdjustedLocaleList = v2; // static androidx.core.os.LocaleListHelper
        v2 = androidx.core.os.LocaleListHelper.sDefaultLocaleList; // static androidx.core.os.LocaleListHelper
        } // end synchronized v1
        return v2;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

    static androidx.core.os.LocaleListHelper getEmptyLocaleList() {
        v0 = androidx.core.os.LocaleListHelper.sEmptyLocaleList; // static androidx.core.os.LocaleListHelper
        return v0;
    }

    private static java.lang.String getLikelyScript(java.util.Locale p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = "";
        v2 = 21;
        if (v0 < v2) goto L_002c;
        // virtual: java.util.Locale.getScript -> java.lang.String
        result = java.util.Locale.getScript(v3);
        v0 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v2 = result;
        if (v2 != null) goto L_002a;
        return v0;
        return v1;
        return v1;
    }

    private static boolean isPseudoLocale(java.lang.String p0) {
        v1 = p0;
        v0 = "en-XA";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v1);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = "ar-XB";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

    private static boolean isPseudoLocale(java.util.Locale p0) {
        v1 = p0;
        v0 = androidx.core.os.LocaleListHelper.LOCALE_EN_XA; // static java.util.Locale
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v0, v1);
        v0 = result;
        if (v0 != null) goto L_002a;
        v0 = androidx.core.os.LocaleListHelper.LOCALE_AR_XB; // static java.util.Locale
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0026;
        goto L_002a;
        v0 = 0;
        goto L_002c;
        v0 = 1;
        return v0;
    }

    static boolean isPseudoLocalesOnly(java.lang.String[] p0) {
        v6 = p0;
        v0 = 1;
        if (v6 != null) goto L_000c;
        return v0;
        v1 = v6.length;
        v2 = 3;
        v3 = 0;
        if (v1 <= v2) goto L_0018;
        return v3;
        v1 = v6.length;
        v2 = 0;
        if (v2 >= v1) goto L_0044;
        v4 = v0[v6];
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v4);
        v5 = result;
        if (v5 != null) goto L_003e;
        // static: androidx.core.os.LocaleListHelper.isPseudoLocale -> boolean
        result = androidx.core.os.LocaleListHelper.isPseudoLocale(v4);
        v5 = result;
        if (v5 != null) goto L_003e;
        return v3;
        v2 = v2 + 1;
        goto L_001c;
        return v0;
    }

    private static int matchScore(java.util.Locale p0, java.util.Locale p1) {
        v5 = p0;
        v6 = p1;
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v5, v6);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0018;
        return v1;
        // virtual: java.util.Locale.getLanguage -> java.lang.String
        result = java.util.Locale.getLanguage(v5);
        v0 = result;
        // virtual: java.util.Locale.getLanguage -> java.lang.String
        result = java.util.Locale.getLanguage(v6);
        v2 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v2);
        v0 = result;
        v2 = 0;
        if (v0 != null) goto L_0038;
        return v2;
        // static: androidx.core.os.LocaleListHelper.isPseudoLocale -> boolean
        result = androidx.core.os.LocaleListHelper.isPseudoLocale(v5);
        v0 = result;
        if (v0 != null) goto L_00a6;
        // static: androidx.core.os.LocaleListHelper.isPseudoLocale -> boolean
        result = androidx.core.os.LocaleListHelper.isPseudoLocale(v6);
        v0 = result;
        if (v0 == null) goto L_0052;
        goto L_00a6;
        // static: androidx.core.os.LocaleListHelper.getLikelyScript -> java.lang.String
        result = androidx.core.os.LocaleListHelper.getLikelyScript(v5);
        v0 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v3 = result;
        if (v3 == null) goto L_0094;
        // virtual: java.util.Locale.getCountry -> java.lang.String
        result = java.util.Locale.getCountry(v5);
        v3 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v3);
        v4 = result;
        if (v4 != null) goto L_0092;
        // virtual: java.util.Locale.getCountry -> java.lang.String
        result = java.util.Locale.getCountry(v6);
        v4 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v4);
        v4 = result;
        if (v4 == null) goto L_0090;
        goto L_0092;
        v1 = 0;
        return v1;
        // static: androidx.core.os.LocaleListHelper.getLikelyScript -> java.lang.String
        result = androidx.core.os.LocaleListHelper.getLikelyScript(v6);
        v1 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v1);
        v2 = result;
        return v2;
        return v2;
    }

    static void setDefault(androidx.core.os.LocaleListHelper p0) {
        v1 = p0;
        v0 = 0;
        androidx.core.os.LocaleListHelper.setDefault(v1, v0);
        return;
    }

    static void setDefault(androidx.core.os.LocaleListHelper p0, int p1) {
        v4 = p0;
        v5 = p1;
        if (v4 == null) goto L_0074;
        // virtual: androidx.core.os.LocaleListHelper.isEmpty -> boolean
        result = androidx.core.os.LocaleListHelper.isEmpty(v4);
        v0 = result;
        if (v0 != null) goto L_0062;
        v0 = androidx.core.os.LocaleListHelper.sLock; // static java.lang.Object
        synchronized (v0) {
        // virtual: androidx.core.os.LocaleListHelper.get -> java.util.Locale
        result = androidx.core.os.LocaleListHelper.get(v4, v5);
        v1 = result;
        androidx.core.os.LocaleListHelper.sLastDefaultLocale = v1; // static java.util.Locale
        java.util.Locale.setDefault(v1);
        androidx.core.os.LocaleListHelper.sLastExplicitlySetLocaleList = v4; // static androidx.core.os.LocaleListHelper
        androidx.core.os.LocaleListHelper.sDefaultLocaleList = v4; // static androidx.core.os.LocaleListHelper
        if (v5 != null) goto L_0042;
        androidx.core.os.LocaleListHelper.sDefaultAdjustedLocaleList = v4; // static androidx.core.os.LocaleListHelper
        goto L_0058;
        v1 = new androidx.core.os.LocaleListHelper();
        v2 = androidx.core.os.LocaleListHelper.sLastDefaultLocale; // static java.util.Locale
        v3 = androidx.core.os.LocaleListHelper.sDefaultLocaleList; // static androidx.core.os.LocaleListHelper
        v1 = /* new androidx.core.os.LocaleListHelper(v2, v3); */ androidx.core.os.LocaleListHelper.<init>(v1, v2, v3);
        androidx.core.os.LocaleListHelper.sDefaultAdjustedLocaleList = v1; // static androidx.core.os.LocaleListHelper
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "locales is empty";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.NullPointerException();
        v1 = "locales is null";
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public void setPagerAdapter(androidx.viewpager.widget.PagerAdapter p0, boolean p1) {
        v6 = this;
        v7 = p0;
        v0 = 1;
        if (v7 != v6) goto L_0010;
        return v0;
        v1 = (v7 instanceof androidx.core.os.LocaleListHelper) ? 1 : 0;
        v2 = 0;
        if (v1 != null) goto L_001c;
        return v2;
        v1 = v7;
        v1 = (androidx.core.os.LocaleListHelper) v0;
        v1 = v1.mList; // java.util.Locale[]
        v3 = v6.mList; // java.util.Locale[]
        v3 = v3.length;
        v4 = v1.length;
        if (v3 == v4) goto L_0034;
        return v2;
        v3 = 0;
        v4 = v6.mList; // java.util.Locale[]
        v5 = v4.length;
        if (v3 >= v5) goto L_005c;
        v4 = v0[v4];
        v5 = v0[v1];
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v4, v5);
        v4 = result;
        if (v4 != null) goto L_0056;
        return v2;
        v3 = v3 + 1;
        goto L_0036;
        return v0;
    }

     void setScrollPosition(int p0, float p1, boolean p2, boolean p3) {
        v2 = this;
        v3 = p0;
        if (v3 < 0) goto L_001c;
        v0 = v2.mList; // java.util.Locale[]
        v1 = v0.length;
        if (v3 >= v1) goto L_001c;
        v0 = v0[v0];
        goto L_001e;
        v0 = 0;
        return v0;
    }

     void setSelectedTabIndicatorGravity(int p0) {
        v2 = this;
        v3 = p0;
        // static: java.util.Arrays.asList -> java.util.List
        result = java.util.Arrays.asList(v3);
        v0 = result;
        v1 = 0;
        // direct: androidx.core.os.LocaleListHelper.computeFirstMatch -> java.util.Locale
        result = androidx.core.os.LocaleListHelper.computeFirstMatch(v2, v0, v1);
        v0 = result;
        return v0;
    }

     void setSelectedTabIndicatorHeight(int p0) {
        v2 = this;
        v3 = p0;
        // static: java.util.Arrays.asList -> java.util.List
        result = java.util.Arrays.asList(v3);
        v0 = result;
        v1 = 0;
        // direct: androidx.core.os.LocaleListHelper.computeFirstMatchIndex -> int
        result = androidx.core.os.LocaleListHelper.computeFirstMatchIndex(v2, v0, v1);
        v0 = result;
        return v0;
    }

     void setSelectedTabView(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        // direct: androidx.core.os.LocaleListHelper.computeFirstMatchIndex -> int
        result = androidx.core.os.LocaleListHelper.computeFirstMatchIndex(v1, v2, v0);
        v0 = result;
        return v0;
    }

     void setTabGravity(int p0) {
        v1 = this;
        v2 = p0;
        // static: java.util.Arrays.asList -> java.util.List
        result = java.util.Arrays.asList(v2);
        v0 = result;
        // virtual: androidx.core.os.LocaleListHelper.getFirstMatchIndexWithEnglishSupported -> int
        result = androidx.core.os.LocaleListHelper.getFirstMatchIndexWithEnglishSupported(v1, v0);
        v0 = result;
        return v0;
    }

     void setTabIconTint(android.content.res.ColorStateList p0) {
        v2 = this;
        v3 = p0;
        // static: java.util.Arrays.asList -> java.util.List
        result = java.util.Arrays.asList(v3);
        v0 = result;
        v1 = 1;
        // direct: androidx.core.os.LocaleListHelper.computeFirstMatch -> java.util.Locale
        result = androidx.core.os.LocaleListHelper.computeFirstMatch(v2, v0, v1);
        v0 = result;
        return v0;
    }

    public void setTabIndicatorFullWidth(boolean p0) {
        v4 = this;
        v0 = 1;
        v1 = 0;
        v2 = v4.mList; // java.util.Locale[]
        v3 = v2.length;
        if (v1 >= v3) goto L_002c;
        v3 = v0 * 31;
        v2 = v0[v2];
        // virtual: java.util.Locale.hashCode -> int
        result = java.util.Locale.hashCode(v2);
        v2 = result;
        v0 = v3 + v2;
        v1 = v1 + 1;
        goto L_0008;
        return v0;
    }

     void setTabMode(int p0) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        v1 = v3.mList; // java.util.Locale[]
        v2 = v1.length;
        if (v0 >= v2) goto L_002c;
        v1 = v0[v1];
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v1, v4);
        v1 = result;
        if (v1 == null) goto L_0026;
        return v0;
        v0 = v0 + 1;
        goto L_000a;
        v0 = -1;
        return v0;
    }

     void setTabRippleColor(android.content.res.ColorStateList p0) {
        v1 = this;
        v0 = v1.mList; // java.util.Locale[]
        v0 = v0.length;
        if (v0 != null) goto L_0012;
        v0 = 1;
        goto L_0014;
        v0 = 0;
        return v0;
    }

     void setupWithViewPager(androidx.viewpager.widget.ViewPager p0) {
        v1 = this;
        v0 = v1.mList; // java.util.Locale[]
        v0 = v0.length;
        return v0;
    }

     void setupWithViewPager(androidx.viewpager.widget.ViewPager p0, boolean p1) {
        v1 = this;
        v0 = v1.mStringRepresentation; // java.lang.String
        return v0;
    }

    public void setupWithViewPager(androidx.viewpager.widget.ViewPager p0, boolean p1, boolean p2) {
        v4 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "[";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 0;
        v2 = v4.mList; // java.util.Locale[]
        v3 = v2.length;
        if (v1 >= v3) goto L_004e;
        v2 = v0[v2];
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = v4.mList; // java.util.Locale[]
        v2 = v2.length;
        v2 = v2 + -1;
        if (v1 >= v2) goto L_0048;
        v2 = 44;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v1 = v1 + 1;
        goto L_001c;
        v1 = "]";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

}
