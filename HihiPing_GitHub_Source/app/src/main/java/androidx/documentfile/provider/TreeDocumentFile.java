package androidx.documentfile.provider;

// Decompiled from: Landroidx/documentfile/provider/TreeDocumentFile;
 class TreeDocumentFile extends androidx.documentfile.provider.DocumentFile {


    // --- Instance Fields ---
    private android.content.Context mContext;
    private android.net.Uri mUri;

     void TreeDocumentFile(androidx.documentfile.provider.DocumentFile p0, android.content.Context p1, android.net.Uri p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new androidx.documentfile.provider.DocumentFile(v1); */ androidx.documentfile.provider.DocumentFile.<init>(v0, v1);
        v0.mContext = v2; // android.content.Context
        v0.mUri = v3; // android.net.Uri
        return;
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

    private static android.net.Uri createFile(android.content.Context p0, android.net.Uri p1, java.lang.String p2, java.lang.String p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v2);
        v0 = result;
        // static: android.provider.DocumentsContract.createDocument -> android.net.Uri
        result = android.provider.DocumentsContract.createDocument(v0, v3, v4, v5);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = 0;
        return v1;
    }

    public void method_25066() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.canRead -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.canRead(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25067() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.canWrite -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.canWrite(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25069() {
        v3 = this;
        v4 = v9;
        v0 = v3.mContext; // android.content.Context
        v1 = v3.mUri; // android.net.Uri
        v2 = "vnd.android.document/directory";
        // static: androidx.documentfile.provider.TreeDocumentFile.createFile -> android.net.Uri
        result = androidx.documentfile.provider.TreeDocumentFile.createFile(v0, v1, v2, v4);
        v0 = result;
        if (v0 == null) goto L_0032;
        v1 = new androidx.documentfile.provider.TreeDocumentFile();
        v2 = v3.mContext; // android.content.Context
        v1 = /* new androidx.documentfile.provider.TreeDocumentFile(v3, v2, v0); */ androidx.documentfile.provider.TreeDocumentFile.<init>(v1, v3, v2, v0);
        goto L_0034;
        v1 = 0;
        return v1;
    }

    public void method_25071() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mContext; // android.content.Context
        v1 = v3.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.TreeDocumentFile.createFile -> android.net.Uri
        result = androidx.documentfile.provider.TreeDocumentFile.createFile(v0, v1, v4, v5);
        v0 = result;
        if (v0 == null) goto L_0030;
        v1 = new androidx.documentfile.provider.TreeDocumentFile();
        v2 = v3.mContext; // android.content.Context
        v1 = /* new androidx.documentfile.provider.TreeDocumentFile(v3, v2, v0); */ androidx.documentfile.provider.TreeDocumentFile.<init>(v1, v3, v2, v0);
        goto L_0032;
        v1 = 0;
        return v1;
    }

    public void method_25072() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v0);
        v0 = result;
        v1 = v2.mUri; // android.net.Uri
        // static: android.provider.DocumentsContract.deleteDocument -> boolean
        result = android.provider.DocumentsContract.deleteDocument(v0, v1);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = 0;
        return v1;
    }

    public void method_25073() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.exists -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.exists(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25074() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.getName -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getName(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25075() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.getType -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getType(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25076() {
        v1 = this;
        v0 = v1.mUri; // android.net.Uri
        return v0;
    }

    public void method_25077() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.isDirectory -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.isDirectory(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25078() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.isFile -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.isFile(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25079() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.isVirtual -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.isVirtual(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25080() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.lastModified -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.lastModified(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25081() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.length -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.length(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25082() {
        v10 = this;
        v0 = v10.mContext; // android.content.Context
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v0);
        v0 = result;
        v1 = v10.mUri; // android.net.Uri
        // static: android.provider.DocumentsContract.getDocumentId -> java.lang.String
        result = android.provider.DocumentsContract.getDocumentId(v1);
        v2 = result;
        // static: android.provider.DocumentsContract.buildChildDocumentsUriUsingTree -> android.net.Uri
        result = android.provider.DocumentsContract.buildChildDocumentsUriUsingTree(v1, v2);
        v7 = result;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v8 = v1;
        v9 = 0;
        v1 = "document_id";
        // filled-new-array java.lang.String[](v1)
        v3 = result;
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v1 = v0;
        v2 = v7;
        result = android.content.ContentResolver.query(v1, v2, v3, v4, v5, v6); // android.database.Cursor
        v1 = result;
        v9 = v1;
        // interface: android.database.Cursor.moveToNext -> boolean
        result = android.database.Cursor.moveToNext(v9);
        v1 = result;
        if (v1 == null) goto L_0080;
        v1 = 0;
        // interface: android.database.Cursor.getString -> java.lang.String
        result = android.database.Cursor.getString(v9, v1);
        v1 = result;
        v2 = v10.mUri; // android.net.Uri
        // static: android.provider.DocumentsContract.buildDocumentUriUsingTree -> android.net.Uri
        result = android.provider.DocumentsContract.buildDocumentUriUsingTree(v2, v1);
        v2 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v8, v2);
        goto L_0054;
        androidx.documentfile.provider.TreeDocumentFile.closeQuietly(v9);
        goto L_00c4;
        v1 = exception;
        goto L_0108;
        v1 = exception;
        v2 = "DocumentFile";
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Failed query: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v3);
        goto L_0082;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v1 = result;
        v1 = new android.net.Uri[v1];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v8, v1);
        v1 = result;
        v1 = (android.net.Uri[]) v0;
        v2 = v1.length;
        v2 = new androidx.documentfile.provider.DocumentFile[v2];
        v3 = 0;
        v4 = v1.length;
        if (v3 >= v4) goto L_0106;
        v4 = new androidx.documentfile.provider.TreeDocumentFile();
        v5 = v10.mContext; // android.content.Context
        v6 = v0[v1];
        v4 = /* new androidx.documentfile.provider.TreeDocumentFile(v10, v5, v6); */ androidx.documentfile.provider.TreeDocumentFile.<init>(v4, v10, v5, v6);
        v0[v2] = v4;
        v3 = v3 + 1;
        goto L_00e4;
        return v2;
        androidx.documentfile.provider.TreeDocumentFile.closeQuietly(v9);
        throw v1;
    }

    public void method_25083() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = v3.mContext; // android.content.Context
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v1);
        v1 = result;
        v2 = v3.mUri; // android.net.Uri
        // static: android.provider.DocumentsContract.renameDocument -> android.net.Uri
        result = android.provider.DocumentsContract.renameDocument(v1, v2, v4);
        v1 = result;
        if (v1 == null) goto L_002e;
        v3.mUri = v1; // android.net.Uri
        v0 = 1;
        return v0;
        return v0;
        v1 = exception;
        return v0;
    }

}
