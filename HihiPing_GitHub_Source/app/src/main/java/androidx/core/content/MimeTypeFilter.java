package androidx.core.content;

// Decompiled from: Landroidx/core/content/MimeTypeFilter;
public final class MimeTypeFilter {


    private void MimeTypeFilter() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.lang.String matches(java.lang.String p0, java.lang.String[] p1) {
        v8 = p0;
        v9 = p1;
        v0 = 0;
        if (v8 != null) goto L_0010;
        return v0;
        v1 = "/";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v8, v1);
        v2 = result;
        v3 = v9.length;
        v4 = 0;
        if (v4 >= v3) goto L_0046;
        v5 = v0[v9];
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v5, v1);
        v6 = result;
        // static: androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter -> boolean
        result = androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(v2, v6);
        v7 = result;
        if (v7 == null) goto L_0040;
        return v5;
        v4 = v4 + 1;
        goto L_0022;
        return v0;
    }

    public static java.lang.String matches(java.lang.String[] p0, java.lang.String p1) {
        v8 = p0;
        v9 = p1;
        v0 = 0;
        if (v8 != null) goto L_0010;
        return v0;
        v1 = "/";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v9, v1);
        v2 = result;
        v3 = v8.length;
        v4 = 0;
        if (v4 >= v3) goto L_0046;
        v5 = v0[v8];
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v5, v1);
        v6 = result;
        // static: androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter -> boolean
        result = androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(v6, v2);
        v7 = result;
        if (v7 == null) goto L_0040;
        return v5;
        v4 = v4 + 1;
        goto L_0022;
        return v0;
    }

    public static boolean matches(java.lang.String p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = "/";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v3, v0);
        v1 = result;
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v4, v0);
        v0 = result;
        // static: androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter -> boolean
        result = androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(v1, v0);
        v2 = result;
        return v2;
    }

    public static java.lang.String[] matchesMany(java.lang.String[] p0, java.lang.String p1) {
        v8 = p0;
        v9 = p1;
        v0 = 0;
        if (v8 != null) goto L_0014;
        v0 = new java.lang.String[v0];
        return v0;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v2 = "/";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v9, v2);
        v3 = result;
        v4 = v8.length;
        if (v0 >= v4) goto L_0056;
        v5 = v0[v8];
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v5, v2);
        v6 = result;
        // static: androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter -> boolean
        result = androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(v6, v3);
        v7 = result;
        if (v7 == null) goto L_0050;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v5);
        v0 = v0 + 1;
        goto L_002e;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v0 = result;
        v0 = new java.lang.String[v0];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v1, v0);
        v0 = result;
        v0 = (java.lang.String[]) v0;
        return v0;
    }

    private static boolean mimeTypeAgainstFilter(java.lang.String[] p0, java.lang.String[] p1) {
        v5 = p0;
        v6 = p1;
        v0 = v6.length;
        v1 = 2;
        if (v0 != v1) goto L_00a2;
        v0 = 0;
        v2 = v0[v6];
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v2);
        v2 = result;
        if (v2 != null) goto L_0090;
        v2 = 1;
        v3 = v0[v6];
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v3);
        v3 = result;
        if (v3 != null) goto L_0090;
        v3 = v5.length;
        if (v3 == v1) goto L_003c;
        return v0;
        v1 = v0[v6];
        v3 = "*";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v1);
        v1 = result;
        if (v1 != null) goto L_0068;
        v1 = v0[v6];
        v4 = v0[v5];
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v4);
        v1 = result;
        if (v1 != null) goto L_0068;
        return v0;
        v1 = v0[v6];
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v1);
        v1 = result;
        if (v1 != null) goto L_008e;
        v1 = v0[v6];
        v3 = v0[v5];
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v3);
        v1 = result;
        if (v1 != null) goto L_008e;
        return v0;
        return v2;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Ill-formatted MIME type filter. Type or subtype empty.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Ill-formatted MIME type filter. Must be type/subtype.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

}
