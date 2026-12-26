package androidx.core.os;

// Decompiled from: Landroidx/core/os/LocaleHelper;
final class LocaleHelper {


    private void LocaleHelper() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static java.util.Locale forLanguageTag(java.lang.String p0) {
        v6 = p0;
        v0 = "-";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v6, v0);
        v1 = result;
        v2 = -1;
        v3 = 2;
        v4 = 0;
        v5 = 1;
        if (v1 == null) goto L_0076;
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v6, v0, v2);
        v0 = result;
        v1 = v0.length;
        if (v1 <= v3) goto L_0044;
        v1 = new java.util.Locale();
        v2 = v0[v0];
        v4 = v0[v0];
        v3 = v0[v0];
        v1 = /* new java.util.Locale(v2, v4, v3); */ java.util.Locale.<init>(v1, v2, v4, v3);
        return v1;
        v1 = v0.length;
        if (v1 <= v5) goto L_005e;
        v1 = new java.util.Locale();
        v2 = v0[v0];
        v3 = v0[v0];
        v1 = /* new java.util.Locale(v2, v3); */ java.util.Locale.<init>(v1, v2, v3);
        return v1;
        v1 = v0.length;
        if (v1 != v5) goto L_0074;
        v1 = new java.util.Locale();
        v2 = v0[v0];
        v1 = /* new java.util.Locale(v2); */ java.util.Locale.<init>(v1, v2);
        return v1;
        goto L_00e0;
        v0 = "_";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v6, v0);
        v1 = result;
        if (v1 == null) goto L_011c;
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v6, v0, v2);
        v0 = result;
        v1 = v0.length;
        if (v1 <= v3) goto L_00ae;
        v1 = new java.util.Locale();
        v2 = v0[v0];
        v4 = v0[v0];
        v3 = v0[v0];
        v1 = /* new java.util.Locale(v2, v4, v3); */ java.util.Locale.<init>(v1, v2, v4, v3);
        return v1;
        v1 = v0.length;
        if (v1 <= v5) goto L_00c8;
        v1 = new java.util.Locale();
        v2 = v0[v0];
        v3 = v0[v0];
        v1 = /* new java.util.Locale(v2, v3); */ java.util.Locale.<init>(v1, v2, v3);
        return v1;
        v1 = v0.length;
        if (v1 != v5) goto L_00de;
        v1 = new java.util.Locale();
        v2 = v0[v0];
        v1 = /* new java.util.Locale(v2); */ java.util.Locale.<init>(v1, v2);
        return v1;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Can not parse language tag: [";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6);
        v2 = "]";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.util.Locale();
        v0 = /* new java.util.Locale(v6); */ java.util.Locale.<init>(v0, v6);
        return v0;
    }

    static java.lang.String toLanguageTag(java.util.Locale p0) {
        v3 = p0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.util.Locale.getLanguage -> java.lang.String
        result = java.util.Locale.getLanguage(v3);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.util.Locale.getCountry -> java.lang.String
        result = java.util.Locale.getCountry(v3);
        v1 = result;
        if (v1 == null) goto L_004e;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v1);
        v2 = result;
        if (v2 != null) goto L_004e;
        v2 = "-";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.util.Locale.getCountry -> java.lang.String
        result = java.util.Locale.getCountry(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v2 = result;
        return v2;
    }

}
