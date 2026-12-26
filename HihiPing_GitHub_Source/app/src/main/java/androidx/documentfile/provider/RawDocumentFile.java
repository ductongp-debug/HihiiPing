package androidx.documentfile.provider;

// Decompiled from: Landroidx/documentfile/provider/RawDocumentFile;
 class RawDocumentFile extends androidx.documentfile.provider.DocumentFile {


    // --- Instance Fields ---
    private java.io.File mFile;

     void RawDocumentFile(androidx.documentfile.provider.DocumentFile p0, java.io.File p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.documentfile.provider.DocumentFile(v1); */ androidx.documentfile.provider.DocumentFile.<init>(v0, v1);
        v0.mFile = v2; // java.io.File
        return;
    }

    private static boolean deleteContents(java.io.File p0) {
        v7 = p0;
        // virtual: java.io.File.listFiles -> java.io.File[]
        result = java.io.File.listFiles(v7);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0078;
        v2 = v0.length;
        v3 = 0;
        if (v3 >= v2) goto L_0078;
        v4 = v0[v0];
        // virtual: java.io.File.isDirectory -> boolean
        result = java.io.File.isDirectory(v4);
        v5 = result;
        if (v5 == null) goto L_0034;
        // static: androidx.documentfile.provider.RawDocumentFile.deleteContents -> boolean
        result = androidx.documentfile.provider.RawDocumentFile.deleteContents(v4);
        v5 = result;
        v1 &= v5;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v4);
        v5 = result;
        if (v5 != null) goto L_0072;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Failed to delete ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v6 = "DocumentFile";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v6, v5);
        v1 = 0;
        v3 = v3 + 1;
        goto L_0016;
        return v1;
    }

    private static java.lang.String getTypeForName(java.lang.String p0) {
        v3 = p0;
        v0 = 46;
        // virtual: java.lang.String.lastIndexOf -> int
        result = java.lang.String.lastIndexOf(v3, v0);
        v0 = result;
        if (v0 < 0) goto L_003e;
        v1 = v0 + 1;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v3, v1);
        v1 = result;
        // virtual: java.lang.String.toLowerCase -> java.lang.String
        result = java.lang.String.toLowerCase(v1);
        v1 = result;
        // static: android.webkit.MimeTypeMap.getSingleton -> android.webkit.MimeTypeMap
        result = android.webkit.MimeTypeMap.getSingleton();
        v2 = result;
        // virtual: android.webkit.MimeTypeMap.getMimeTypeFromExtension -> java.lang.String
        result = android.webkit.MimeTypeMap.getMimeTypeFromExtension(v2, v1);
        v2 = result;
        if (v2 == null) goto L_003e;
        return v2;
        v1 = "application/octet-stream";
        return v1;
    }

    public void method_24999() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.canRead -> boolean
        result = java.io.File.canRead(v0);
        v0 = result;
        return v0;
    }

    public void method_25000() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.canWrite -> boolean
        result = java.io.File.canWrite(v0);
        v0 = result;
        return v0;
    }

    public void method_25001() {
        v2 = this;
        v3 = v8;
        v0 = new java.io.File();
        v1 = v2.mFile; // java.io.File
        v0 = /* new java.io.File(v1, v3); */ java.io.File.<init>(v0, v1, v3);
        // virtual: java.io.File.isDirectory -> boolean
        result = java.io.File.isDirectory(v0);
        v1 = result;
        if (v1 != null) goto L_0034;
        // virtual: java.io.File.mkdir -> boolean
        result = java.io.File.mkdir(v0);
        v1 = result;
        if (v1 == null) goto L_0030;
        goto L_0034;
        v1 = 0;
        return v1;
        v1 = new androidx.documentfile.provider.RawDocumentFile();
        v1 = /* new androidx.documentfile.provider.RawDocumentFile(v2, v0); */ androidx.documentfile.provider.RawDocumentFile.<init>(v1, v2, v0);
        return v1;
    }

    public void method_25002() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        // static: android.webkit.MimeTypeMap.getSingleton -> android.webkit.MimeTypeMap
        result = android.webkit.MimeTypeMap.getSingleton();
        v0 = result;
        // virtual: android.webkit.MimeTypeMap.getExtensionFromMimeType -> java.lang.String
        result = android.webkit.MimeTypeMap.getExtensionFromMimeType(v0, v6);
        v0 = result;
        if (v0 == null) goto L_004a;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v7);
        v2 = ".";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v7 = result;
        v1 = new java.io.File();
        v2 = v5.mFile; // java.io.File
        v1 = /* new java.io.File(v2, v7); */ java.io.File.<init>(v1, v2, v7);
        // virtual: java.io.File.createNewFile -> boolean
        result = java.io.File.createNewFile(v1);
        v2 = new androidx.documentfile.provider.RawDocumentFile();
        v2 = /* new androidx.documentfile.provider.RawDocumentFile(v5, v1); */ androidx.documentfile.provider.RawDocumentFile.<init>(v2, v5, v1);
        return v2;
        v2 = exception;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Failed to createFile: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "DocumentFile";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v4, v3);
        v3 = 0;
        return v3;
    }

    public void method_25003() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // static: androidx.documentfile.provider.RawDocumentFile.deleteContents -> boolean
        result = androidx.documentfile.provider.RawDocumentFile.deleteContents(v0);
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        v0 = result;
        return v0;
    }

    public void method_25005() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v0);
        v0 = result;
        return v0;
    }

    public void method_25006() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.getName -> java.lang.String
        result = java.io.File.getName(v0);
        v0 = result;
        return v0;
    }

    public void method_25007() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.isDirectory -> boolean
        result = java.io.File.isDirectory(v0);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = 0;
        return v0;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.getName -> java.lang.String
        result = java.io.File.getName(v0);
        v0 = result;
        // static: androidx.documentfile.provider.RawDocumentFile.getTypeForName -> java.lang.String
        result = androidx.documentfile.provider.RawDocumentFile.getTypeForName(v0);
        v0 = result;
        return v0;
    }

    public void method_25009() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // static: android.net.Uri.fromFile -> android.net.Uri
        result = android.net.Uri.fromFile(v0);
        v0 = result;
        return v0;
    }

    public void method_25010() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.isDirectory -> boolean
        result = java.io.File.isDirectory(v0);
        v0 = result;
        return v0;
    }

    public void method_25011() {
        v1 = this;
        v0 = v1.mFile; // java.io.File
        // virtual: java.io.File.isFile -> boolean
        result = java.io.File.isFile(v0);
        v0 = result;
        return v0;
    }

    public void method_25012() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_25013() {
        v2 = this;
        v0 = v2.mFile; // java.io.File
        // virtual: java.io.File.lastModified -> long
        result = java.io.File.lastModified(v0);
        v0 = result;
        return v0;
    }

    public void method_25014() {
        v2 = this;
        v0 = v2.mFile; // java.io.File
        // virtual: java.io.File.length -> long
        result = java.io.File.length(v0);
        v0 = result;
        return v0;
    }

    public void method_25015() {
        v6 = this;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = v6.mFile; // java.io.File
        // virtual: java.io.File.listFiles -> java.io.File[]
        result = java.io.File.listFiles(v1);
        v1 = result;
        if (v1 == null) goto L_0040;
        v2 = v1.length;
        v3 = 0;
        if (v3 >= v2) goto L_0040;
        v4 = v0[v1];
        v5 = new androidx.documentfile.provider.RawDocumentFile();
        v5 = /* new androidx.documentfile.provider.RawDocumentFile(v6, v4); */ androidx.documentfile.provider.RawDocumentFile.<init>(v5, v6, v4);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v5);
        v3 = v3 + 1;
        goto L_0022;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        v2 = new androidx.documentfile.provider.DocumentFile[v2];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v0, v2);
        v2 = result;
        v2 = (androidx.documentfile.provider.DocumentFile[]) v0;
        return v2;
    }

    public void method_25016() {
        v2 = this;
        v3 = v8;
        v0 = new java.io.File();
        v1 = v2.mFile; // java.io.File
        // virtual: java.io.File.getParentFile -> java.io.File
        result = java.io.File.getParentFile(v1);
        v1 = result;
        v0 = /* new java.io.File(v1, v3); */ java.io.File.<init>(v0, v1, v3);
        v1 = v2.mFile; // java.io.File
        // virtual: java.io.File.renameTo -> boolean
        result = java.io.File.renameTo(v1, v0);
        v1 = result;
        if (v1 == null) goto L_0036;
        v2.mFile = v0; // java.io.File
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

}
