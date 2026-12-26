package androidx.core.text;

// Decompiled from: Landroidx/core/text/TextUtilsCompat;
public final class TextUtilsCompat {

    // --- Static Fields ---
    private static java.lang.String ARAB_SCRIPT_SUBTAG;
    private static java.lang.String HEBR_SCRIPT_SUBTAG;
    private static final java.util.Locale ROOT;

    static {
        v0 = "Arab";
        androidx.core.text.TextUtilsCompat.ARAB_SCRIPT_SUBTAG = v0; // static java.lang.String
        v0 = "Hebr";
        androidx.core.text.TextUtilsCompat.HEBR_SCRIPT_SUBTAG = v0; // static java.lang.String
        v0 = new java.util.Locale();
        v1 = "";
        v0 = /* new java.util.Locale(v1, v1); */ java.util.Locale.<init>(v0, v1, v1);
        androidx.core.text.TextUtilsCompat.ROOT = v0; // static java.util.Locale
        return;
    }

    private void TextUtilsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static int getLayoutDirectionFromFirstChar(java.util.Locale p0) {
        v2 = p0;
        // virtual: java.util.Locale.getDisplayName -> java.lang.String
        result = java.util.Locale.getDisplayName(v2, v2);
        v0 = result;
        v1 = 0;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v0, v1);
        v0 = result;
        // static: java.lang.Character.getDirectionality -> byte
        result = java.lang.Character.getDirectionality(v0);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        return v1;
        v0 = 1;
        return v0;
        v0 = v1;
        v0 = v0;
        v0 = v0;
    }

    public static int getLayoutDirectionFromLocale(java.util.Locale p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // static: android.text.TextUtils.getLayoutDirectionFromLocale -> int
        result = android.text.TextUtils.getLayoutDirectionFromLocale(v2);
        v0 = result;
        return v0;
        if (v2 == null) goto L_006c;
        v0 = androidx.core.text.TextUtilsCompat.ROOT; // static java.util.Locale
        // virtual: java.util.Locale.equals -> boolean
        result = java.util.Locale.equals(v2, v0);
        v0 = result;
        if (v0 != null) goto L_006c;
        // static: androidx.core.text.ICUCompat.maximizeAndGetScript -> java.lang.String
        result = androidx.core.text.ICUCompat.maximizeAndGetScript(v2);
        v0 = result;
        if (v0 != null) goto L_0044;
        // static: androidx.core.text.TextUtilsCompat.getLayoutDirectionFromFirstChar -> int
        result = androidx.core.text.TextUtilsCompat.getLayoutDirectionFromFirstChar(v2);
        v1 = result;
        return v1;
        v1 = "Arab";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v0, v1);
        v1 = result;
        if (v1 != null) goto L_0068;
        v1 = "Hebr";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v0, v1);
        v1 = result;
        if (v1 == null) goto L_006c;
        v1 = 1;
        return v1;
        v0 = 0;
        return v0;
    }

    public static java.lang.String htmlEncode(java.lang.String p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // static: android.text.TextUtils.htmlEncode -> java.lang.String
        result = android.text.TextUtils.htmlEncode(v4);
        v0 = result;
        return v0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = 0;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v4);
        v2 = result;
        if (v1 >= v2) goto L_0096;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v4, v1);
        v2 = result;
        switch (v2) { /* packed/sparse-switch */ }
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_008e;
        v3 = "&gt;";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        goto L_008e;
        v3 = "&lt;";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        goto L_008e;
        v3 = "&#39;";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        goto L_008e;
        v3 = "&amp;";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        goto L_008e;
        v3 = "&quot;";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v1 = v1 + 1;
        goto L_0026;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
        v0 = v0;
        // fill-array-data v0
        if (v0 > 0) goto L_00b0;
        // op_0x3e
        v0 = new byte[v0];
        v0 = byte.class;
        v0 = 0.0f; // 0x00000000
        return;
        v0 = v0;
    }

}
