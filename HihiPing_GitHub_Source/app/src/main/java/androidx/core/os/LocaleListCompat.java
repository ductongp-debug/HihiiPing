package androidx.core.os;

// Decompiled from: Landroidx/core/os/LocaleListCompat;
public final class LocaleListCompat {

    // --- Static Fields ---
    static final androidx.core.os.LocaleListInterface IMPL;
    private static final androidx.core.os.LocaleListCompat sEmptyLocaleList;

    static {
        v0 = new androidx.core.os.LocaleListCompat();
        v0 = /* new androidx.core.os.LocaleListCompat(); */ androidx.core.os.LocaleListCompat.<init>(v0);
        androidx.core.os.LocaleListCompat.sEmptyLocaleList = v0; // static androidx.core.os.LocaleListCompat
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002a;
        v0 = new androidx.core.os.LocaleListCompat$LocaleListCompatApi24Impl();
        v0 = /* new androidx.core.os.LocaleListCompat$LocaleListCompatApi24Impl(); */ androidx.core.os.LocaleListCompat$LocaleListCompatApi24Impl.<init>(v0);
        androidx.core.os.LocaleListCompat.IMPL = v0; // static androidx.core.os.LocaleListInterface
        goto L_0038;
        v0 = new androidx.core.os.LocaleListCompat$LocaleListCompatBaseImpl();
        v0 = /* new androidx.core.os.LocaleListCompat$LocaleListCompatBaseImpl(); */ androidx.core.os.LocaleListCompat$LocaleListCompatBaseImpl.<init>(v0);
        androidx.core.os.LocaleListCompat.IMPL = v0; // static androidx.core.os.LocaleListInterface
        return;
    }

    private void LocaleListCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.core.os.LocaleListCompat create(java.util.Locale[] p0) {
        v1 = p0;
        v0 = new androidx.core.os.LocaleListCompat();
        v0 = /* new androidx.core.os.LocaleListCompat(); */ androidx.core.os.LocaleListCompat.<init>(v0);
        androidx.core.os.LocaleListCompat.setLocaleListArray(v0, v1);
        return v0;
    }

    public static androidx.core.os.LocaleListCompat forLanguageTags(java.lang.String p0) {
        v5 = p0;
        if (v5 == null) goto L_0076;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v5);
        v0 = result;
        if (v0 == null) goto L_0016;
        goto L_0076;
        v0 = -1;
        v1 = ",";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v5, v1, v0);
        v0 = result;
        v1 = v0.length;
        v1 = new java.util.Locale[v1];
        v2 = 0;
        v3 = v1.length;
        if (v2 >= v3) goto L_0064;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 21;
        if (v3 < v4) goto L_004e;
        v3 = v0[v0];
        // static: java.util.Locale.forLanguageTag -> java.util.Locale
        result = java.util.Locale.forLanguageTag(v3);
        v3 = result;
        goto L_005a;
        v3 = v0[v0];
        // static: androidx.core.os.LocaleHelper.forLanguageTag -> java.util.Locale
        result = androidx.core.os.LocaleHelper.forLanguageTag(v3);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_002e;
        v2 = new androidx.core.os.LocaleListCompat();
        v2 = /* new androidx.core.os.LocaleListCompat(); */ androidx.core.os.LocaleListCompat.<init>(v2);
        androidx.core.os.LocaleListCompat.setLocaleListArray(v2, v1);
        return v2;
        // static: androidx.core.os.LocaleListCompat.getEmptyLocaleList -> androidx.core.os.LocaleListCompat
        result = androidx.core.os.LocaleListCompat.getEmptyLocaleList();
        v0 = result;
        return v0;
    }

    public static androidx.core.os.LocaleListCompat getAdjustedDefault() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        // static: android.os.LocaleList.getAdjustedDefault -> android.os.LocaleList
        result = android.os.LocaleList.getAdjustedDefault();
        v0 = result;
        // static: androidx.core.os.LocaleListCompat.wrap -> androidx.core.os.LocaleListCompat
        result = androidx.core.os.LocaleListCompat.wrap(v0);
        v0 = result;
        return v0;
        v0 = 1;
        v0 = new java.util.Locale[v0];
        v1 = 0;
        // static: java.util.Locale.getDefault -> java.util.Locale
        result = java.util.Locale.getDefault();
        v2 = result;
        v0[v0] = v2;
        // static: androidx.core.os.LocaleListCompat.create -> androidx.core.os.LocaleListCompat
        result = androidx.core.os.LocaleListCompat.create(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.os.LocaleListCompat getDefault() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        // static: android.os.LocaleList.getDefault -> android.os.LocaleList
        result = android.os.LocaleList.getDefault();
        v0 = result;
        // static: androidx.core.os.LocaleListCompat.wrap -> androidx.core.os.LocaleListCompat
        result = androidx.core.os.LocaleListCompat.wrap(v0);
        v0 = result;
        return v0;
        v0 = 1;
        v0 = new java.util.Locale[v0];
        v1 = 0;
        // static: java.util.Locale.getDefault -> java.util.Locale
        result = java.util.Locale.getDefault();
        v2 = result;
        v0[v0] = v2;
        // static: androidx.core.os.LocaleListCompat.create -> androidx.core.os.LocaleListCompat
        result = androidx.core.os.LocaleListCompat.create(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.os.LocaleListCompat getEmptyLocaleList() {
        v0 = androidx.core.os.LocaleListCompat.sEmptyLocaleList; // static androidx.core.os.LocaleListCompat
        return v0;
    }

    private void setLocaleList(android.os.LocaleList p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.os.LocaleList.size -> int
        result = android.os.LocaleList.size(v5);
        v0 = result;
        if (v0 <= 0) goto L_003a;
        v1 = new java.util.Locale[v0];
        v2 = 0;
        if (v2 >= v0) goto L_0030;
        // virtual: android.os.LocaleList.get -> java.util.Locale
        result = android.os.LocaleList.get(v5, v2);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_001a;
        v2 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        androidx.core.os.LocaleListInterface.setLocaleList(v2, v1);
        return;
    }

    private void setLocaleListArray(java.util.Locale[] p0) {
        v1 = this;
        v2 = p0;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        androidx.core.os.LocaleListInterface.setLocaleList(v0, v2);
        return;
    }

    public static androidx.core.os.LocaleListCompat wrap(java.lang.Object p0) {
        v2 = p0;
        v0 = new androidx.core.os.LocaleListCompat();
        v0 = /* new androidx.core.os.LocaleListCompat(); */ androidx.core.os.LocaleListCompat.<init>(v0);
        v1 = (v2 instanceof android.os.LocaleList) ? 1 : 0;
        if (v1 == null) goto L_0022;
        v1 = v2;
        v1 = (android.os.LocaleList) v0;
        androidx.core.os.LocaleListCompat.setLocaleList(v0, v1);
        return v0;
    }

    public android.content.Context getContext() {
        v1 = this;
        v2 = v7;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.equals -> boolean
        result = androidx.core.os.LocaleListInterface.equals(v0, v2);
        v0 = result;
        return v0;
    }

    public int getMeasuredWidth() {
        v1 = this;
        v2 = v7;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.get -> java.util.Locale
        result = androidx.core.os.LocaleListInterface.get(v0, v2);
        v0 = result;
        return v0;
    }

    public int getPaddingTop() {
        v1 = this;
        v2 = v7;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.getFirstMatch -> java.util.Locale
        result = androidx.core.os.LocaleListInterface.getFirstMatch(v0, v2);
        v0 = result;
        return v0;
    }

    public android.view.ViewParent getParent() {
        v1 = this;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.hashCode -> int
        result = androidx.core.os.LocaleListInterface.hashCode(v0);
        v0 = result;
        return v0;
    }

    public android.content.res.Resources getResources() {
        v1 = this;
        v2 = v7;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.indexOf -> int
        result = androidx.core.os.LocaleListInterface.indexOf(v0, v2);
        v0 = result;
        return v0;
    }

    public int getScrollX() {
        v1 = this;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.isEmpty -> boolean
        result = androidx.core.os.LocaleListInterface.isEmpty(v0);
        v0 = result;
        return v0;
    }

    public int getTabCount() {
        v1 = this;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.size -> int
        result = androidx.core.os.LocaleListInterface.size(v0);
        v0 = result;
        return v0;
    }

    public int getTabGravity() {
        v1 = this;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.toLanguageTags -> java.lang.String
        result = androidx.core.os.LocaleListInterface.toLanguageTags(v0);
        v0 = result;
        return v0;
    }

    public android.content.res.ColorStateList getTabIconTint() {
        v1 = this;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.toString -> java.lang.String
        result = androidx.core.os.LocaleListInterface.toString(v0);
        v0 = result;
        return v0;
    }

    public int getTabIndicatorGravity() {
        v1 = this;
        v0 = androidx.core.os.LocaleListCompat.IMPL; // static androidx.core.os.LocaleListInterface
        // interface: androidx.core.os.LocaleListInterface.getLocaleList -> java.lang.Object
        result = androidx.core.os.LocaleListInterface.getLocaleList(v0);
        v0 = result;
        return v0;
    }

}
