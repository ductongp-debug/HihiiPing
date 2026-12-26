package androidx.documentfile.provider;

// Decompiled from: Landroidx/documentfile/provider/DocumentsContractApi19;
 class DocumentsContractApi19 {

    // --- Static Fields ---
    private static final int FLAG_VIRTUAL_DOCUMENT;
    private static java.lang.String TAG;

    static {
        v0 = "DocumentFile";
        androidx.documentfile.provider.DocumentsContractApi19.TAG = v0; // static java.lang.String
        return;
    }

    private void DocumentsContractApi19() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean canRead(android.content.Context p0, android.net.Uri p1) {
        v3 = p0;
        v4 = p1;
        v0 = 1;
        // virtual: android.content.Context.checkCallingOrSelfUriPermission -> int
        result = android.content.Context.checkCallingOrSelfUriPermission(v3, v4, v0);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_001a;
        return v2;
        // static: androidx.documentfile.provider.DocumentsContractApi19.getRawType -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getRawType(v3, v4);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_0030;
        return v2;
        return v0;
    }

    public static boolean canWrite(android.content.Context p0, android.net.Uri p1) {
        v5 = p0;
        v6 = p1;
        v0 = 2;
        // virtual: android.content.Context.checkCallingOrSelfUriPermission -> int
        result = android.content.Context.checkCallingOrSelfUriPermission(v5, v6, v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_001a;
        return v1;
        // static: androidx.documentfile.provider.DocumentsContractApi19.getRawType -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getRawType(v5, v6);
        v0 = result;
        v2 = "flags";
        // static: androidx.documentfile.provider.DocumentsContractApi19.queryForInt -> int
        result = androidx.documentfile.provider.DocumentsContractApi19.queryForInt(v5, v6, v2, v1);
        v2 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v3 = result;
        if (v3 == null) goto L_003e;
        return v1;
        v3 = v2 & 4;
        v4 = 1;
        if (v3 == null) goto L_004a;
        return v4;
        v3 = "vnd.android.document/directory";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v0);
        v3 = result;
        if (v3 == null) goto L_0066;
        v3 = v2 & 8;
        if (v3 == null) goto L_0066;
        return v4;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v3 = result;
        if (v3 != null) goto L_007c;
        v3 = v2 & 2;
        if (v3 == null) goto L_007c;
        return v4;
        return v1;
    }

    private static void closeQuietly(java.lang.AutoCloseable p0) {
        v1 = p0;
        if (v1 == null) goto L_0018;
        java.lang.AutoCloseable.close(v1);
        goto L_0018;
        v0 = exception;
        goto L_0018;
        v0 = exception;
        throw v0;
        return;
    }

    public static boolean exists(android.content.Context p0, android.net.Uri p1) {
        v9 = p0;
        v10 = p1;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v9);
        v6 = result;
        v7 = 0;
        v8 = 0;
        v0 = "document_id";
        // filled-new-array java.lang.String[](v0)
        v2 = result;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v6;
        v1 = v10;
        result = android.content.ContentResolver.query(v0, v1, v2, v3, v4, v5); // android.database.Cursor
        v0 = result;
        v7 = v0;
        // interface: android.database.Cursor.getCount -> int
        result = android.database.Cursor.getCount(v7);
        v0 = result;
        if (v0 <= 0) goto L_0044;
        v8 = 1;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v8;
        v0 = exception;
        goto L_008c;
        v0 = exception;
        v1 = "DocumentFile";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Failed query: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v8;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        throw v0;
    }

    public static long getFlags(android.content.Context p0, android.net.Uri p1) {
        v3 = p0;
        v4 = p1;
        v0 = "flags";
        v1 = 0L;
        // static: androidx.documentfile.provider.DocumentsContractApi19.queryForLong -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.queryForLong(v3, v4, v0, v1, v2);
        v0 = result;
        return v0;
    }

    public static java.lang.String getName(android.content.Context p0, android.net.Uri p1) {
        v2 = p0;
        v3 = p1;
        v0 = "_display_name";
        v1 = 0;
        // static: androidx.documentfile.provider.DocumentsContractApi19.queryForString -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.queryForString(v2, v3, v0, v1);
        v0 = result;
        return v0;
    }

    private static java.lang.String getRawType(android.content.Context p0, android.net.Uri p1) {
        v2 = p0;
        v3 = p1;
        v0 = "mime_type";
        v1 = 0;
        // static: androidx.documentfile.provider.DocumentsContractApi19.queryForString -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.queryForString(v2, v3, v0, v1);
        v0 = result;
        return v0;
    }

    public static java.lang.String getType(android.content.Context p0, android.net.Uri p1) {
        v2 = p0;
        v3 = p1;
        // static: androidx.documentfile.provider.DocumentsContractApi19.getRawType -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getRawType(v2, v3);
        v0 = result;
        v1 = "vnd.android.document/directory";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v1 = result;
        if (v1 == null) goto L_0026;
        v1 = 0;
        return v1;
        return v0;
    }

    public static boolean isDirectory(android.content.Context p0, android.net.Uri p1) {
        v2 = p0;
        v3 = p1;
        // static: androidx.documentfile.provider.DocumentsContractApi19.getRawType -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getRawType(v2, v3);
        v0 = result;
        v1 = "vnd.android.document/directory";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v0 = result;
        return v0;
    }

    public static boolean isFile(android.content.Context p0, android.net.Uri p1) {
        v2 = p0;
        v3 = p1;
        // static: androidx.documentfile.provider.DocumentsContractApi19.getRawType -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getRawType(v2, v3);
        v0 = result;
        v1 = "vnd.android.document/directory";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v1 = result;
        if (v1 != null) goto L_0034;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v1 = result;
        if (v1 == null) goto L_0030;
        goto L_0034;
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    public static boolean isVirtual(android.content.Context p0, android.net.Uri p1) {
        v6 = p0;
        v7 = p1;
        // static: android.provider.DocumentsContract.isDocumentUri -> boolean
        result = android.provider.DocumentsContract.isDocumentUri(v6, v7);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // static: androidx.documentfile.provider.DocumentsContractApi19.getFlags -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.getFlags(v6, v7);
        v2 = result;
        v4 = 512L;
        v2 &= v4;
        v4 = 0L;
        v0 = cmp-long(v2, v4);
        if (v0 == null) goto L_0034;
        v1 = 1;
        return v1;
    }

    public static long lastModified(android.content.Context p0, android.net.Uri p1) {
        v3 = p0;
        v4 = p1;
        v0 = "last_modified";
        v1 = 0L;
        // static: androidx.documentfile.provider.DocumentsContractApi19.queryForLong -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.queryForLong(v3, v4, v0, v1, v2);
        v0 = result;
        return v0;
    }

    public static long length(android.content.Context p0, android.net.Uri p1) {
        v3 = p0;
        v4 = p1;
        v0 = "_size";
        v1 = 0L;
        // static: androidx.documentfile.provider.DocumentsContractApi19.queryForLong -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.queryForLong(v3, v4, v0, v1, v2);
        v0 = result;
        return v0;
    }

    private static int queryForInt(android.content.Context p0, android.net.Uri p1, java.lang.String p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = (long) v5;
        // static: androidx.documentfile.provider.DocumentsContractApi19.queryForLong -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.queryForLong(v2, v3, v4, v0, v1);
        v0 = result;
        v1 = (int) v0;
        return v1;
    }

    private static long queryForLong(android.content.Context p0, android.net.Uri p1, java.lang.String p2, long p3) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = v0;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v9);
        v6 = result;
        v7 = 0;
        v0 = 1;
        v2 = new java.lang.String[v0];
        v8 = 0;
        v0[v2] = v11;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v6;
        v1 = v10;
        result = android.content.ContentResolver.query(v0, v1, v2, v3, v4, v5); // android.database.Cursor
        v0 = result;
        v7 = v0;
        // interface: android.database.Cursor.moveToFirst -> boolean
        result = android.database.Cursor.moveToFirst(v7);
        v0 = result;
        if (v0 == null) goto L_0062;
        // interface: android.database.Cursor.isNull -> boolean
        result = android.database.Cursor.isNull(v7, v8);
        v0 = result;
        if (v0 != null) goto L_0062;
        // interface: android.database.Cursor.getLong -> long
        result = android.database.Cursor.getLong(v7, v8);
        v0 = result;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v0;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v12;
        v0 = exception;
        goto L_00ac;
        v0 = exception;
        v1 = "DocumentFile";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Failed query: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v12;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        throw v0;
    }

    private static java.lang.String queryForString(android.content.Context p0, android.net.Uri p1, java.lang.String p2, java.lang.String p3) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v9);
        v6 = result;
        v7 = 0;
        v0 = 1;
        v2 = new java.lang.String[v0];
        v8 = 0;
        v0[v2] = v11;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v0 = v6;
        v1 = v10;
        result = android.content.ContentResolver.query(v0, v1, v2, v3, v4, v5); // android.database.Cursor
        v0 = result;
        v7 = v0;
        // interface: android.database.Cursor.moveToFirst -> boolean
        result = android.database.Cursor.moveToFirst(v7);
        v0 = result;
        if (v0 == null) goto L_0062;
        // interface: android.database.Cursor.isNull -> boolean
        result = android.database.Cursor.isNull(v7, v8);
        v0 = result;
        if (v0 != null) goto L_0062;
        // interface: android.database.Cursor.getString -> java.lang.String
        result = android.database.Cursor.getString(v7, v8);
        v0 = result;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v0;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v12;
        v0 = exception;
        goto L_00ac;
        v0 = exception;
        v1 = "DocumentFile";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Failed query: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        return v12;
        androidx.documentfile.provider.DocumentsContractApi19.closeQuietly(v7);
        throw v0;
    }

}
