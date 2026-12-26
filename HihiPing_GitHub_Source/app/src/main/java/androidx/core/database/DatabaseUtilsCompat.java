package androidx.core.database;

// Decompiled from: Landroidx/core/database/DatabaseUtilsCompat;
public final class DatabaseUtilsCompat {


    private void DatabaseUtilsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.lang.String[] appendSelectionArgs(java.lang.String[] p0, java.lang.String[] p1) {
        v4 = p0;
        v5 = p1;
        if (v4 == null) goto L_0034;
        v0 = v4.length;
        if (v0 != null) goto L_0014;
        goto L_0034;
        v0 = v4.length;
        v1 = v5.length;
        v0 += v1;
        v0 = new java.lang.String[v0];
        v1 = v4.length;
        v2 = 0;
        java.lang.System.arraycopy(v4, v2, v0, v2, v1);
        v1 = v4.length;
        v3 = v5.length;
        java.lang.System.arraycopy(v5, v2, v0, v1, v3);
        return v0;
        return v5;
    }

    public static java.lang.String concatenateWhere(java.lang.String p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v0 = result;
        if (v0 == null) goto L_0016;
        return v3;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v3);
        v0 = result;
        if (v0 == null) goto L_0024;
        return v2;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "(";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v1 = ") AND (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v1 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}
