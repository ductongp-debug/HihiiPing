package androidx.documentfile.provider;

// Decompiled from: Landroidx/documentfile/provider/SingleDocumentFile;
 class SingleDocumentFile extends androidx.documentfile.provider.DocumentFile {


    // --- Instance Fields ---
    private android.content.Context mContext;
    private android.net.Uri mUri;

     void SingleDocumentFile(androidx.documentfile.provider.DocumentFile p0, android.content.Context p1, android.net.Uri p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new androidx.documentfile.provider.DocumentFile(v1); */ androidx.documentfile.provider.DocumentFile.<init>(v0, v1);
        v0.mContext = v2; // android.content.Context
        v0.mUri = v3; // android.net.Uri
        return;
    }

    public void method_25027() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.canRead -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.canRead(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25028() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.canWrite -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.canWrite(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25029() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void method_25030() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void method_25031() {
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

    public void method_25032() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.exists -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.exists(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25033() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.getName -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getName(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25034() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.getType -> java.lang.String
        result = androidx.documentfile.provider.DocumentsContractApi19.getType(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25035() {
        v1 = this;
        v0 = v1.mUri; // android.net.Uri
        return v0;
    }

    public void method_25036() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.isDirectory -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.isDirectory(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25037() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.isFile -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.isFile(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25038() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.isVirtual -> boolean
        result = androidx.documentfile.provider.DocumentsContractApi19.isVirtual(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25039() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.lastModified -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.lastModified(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25040() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mUri; // android.net.Uri
        // static: androidx.documentfile.provider.DocumentsContractApi19.length -> long
        result = androidx.documentfile.provider.DocumentsContractApi19.length(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_25041() {
        v1 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void method_25042() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

}
