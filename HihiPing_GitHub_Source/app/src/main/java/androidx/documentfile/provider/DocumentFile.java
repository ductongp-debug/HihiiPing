package androidx.documentfile.provider;

// Decompiled from: Landroidx/documentfile/provider/DocumentFile;
public abstract class DocumentFile {

    // --- Static Fields ---
    static java.lang.String TAG;

    // --- Instance Fields ---
    private final androidx.documentfile.provider.DocumentFile mParent;

    static {
        v0 = "DocumentFile";
        androidx.documentfile.provider.DocumentFile.TAG = v0; // static java.lang.String
        return;
    }

     void DocumentFile(androidx.documentfile.provider.DocumentFile p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mParent = v1; // androidx.documentfile.provider.DocumentFile
        return;
    }

    public static androidx.documentfile.provider.DocumentFile fromFile(java.io.File p0) {
        v2 = p0;
        v0 = new androidx.documentfile.provider.RawDocumentFile();
        v1 = 0;
        v0 = /* new androidx.documentfile.provider.RawDocumentFile(v1, v2); */ androidx.documentfile.provider.RawDocumentFile.<init>(v0, v1, v2);
        return v0;
    }

    public static androidx.documentfile.provider.DocumentFile fromSingleUri(android.content.Context p0, android.net.Uri p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 19;
        if (v0 < v2) goto L_0022;
        v0 = new androidx.documentfile.provider.SingleDocumentFile();
        v0 = /* new androidx.documentfile.provider.SingleDocumentFile(v1, v3, v4); */ androidx.documentfile.provider.SingleDocumentFile.<init>(v0, v1, v3, v4);
        return v0;
        return v1;
    }

    public static androidx.documentfile.provider.DocumentFile fromTreeUri(android.content.Context p0, android.net.Uri p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 21;
        if (v0 < v2) goto L_0032;
        v0 = new androidx.documentfile.provider.TreeDocumentFile();
        // static: android.provider.DocumentsContract.getTreeDocumentId -> java.lang.String
        result = android.provider.DocumentsContract.getTreeDocumentId(v4);
        v2 = result;
        // static: android.provider.DocumentsContract.buildDocumentUriUsingTree -> android.net.Uri
        result = android.provider.DocumentsContract.buildDocumentUriUsingTree(v4, v2);
        v2 = result;
        v0 = /* new androidx.documentfile.provider.TreeDocumentFile(v1, v3, v2); */ androidx.documentfile.provider.TreeDocumentFile.<init>(v0, v1, v3, v2);
        return v0;
        return v1;
    }

    public static boolean isDocumentUri(android.content.Context p0, android.net.Uri p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        // static: android.provider.DocumentsContract.isDocumentUri -> boolean
        result = android.provider.DocumentsContract.isDocumentUri(v2, v3);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public abstract void method_24923();

    public abstract void method_24924();

    public abstract void method_24925();

    public abstract void method_24926();

    public abstract void method_24927();

    public abstract void method_24928();

    public void method_24929() {
        v5 = this;
        v6 = v11;
        // virtual: androidx.documentfile.provider.DocumentFile.listFiles -> androidx.documentfile.provider.DocumentFile[]
        result = androidx.documentfile.provider.DocumentFile.listFiles(v5);
        v0 = result;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_0038;
        v3 = v0[v0];
        // virtual: androidx.documentfile.provider.DocumentFile.getName -> java.lang.String
        result = androidx.documentfile.provider.DocumentFile.getName(v3);
        v4 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v4);
        v4 = result;
        if (v4 == null) goto L_0032;
        return v3;
        v2 = v2 + 1;
        goto L_0014;
        v0 = 0;
        return v0;
    }

    public abstract void method_24933();

    public void method_24934() {
        v1 = this;
        v0 = v1.mParent; // androidx.documentfile.provider.DocumentFile
        return v0;
    }

    public abstract void method_24935();

    public abstract void method_24936();

    public abstract void method_24937();

    public abstract void method_24939();

    public abstract void method_24940();

    public abstract void method_24941();

    public abstract void method_24942();

    public abstract void method_24943();

    public abstract void method_24944();

}
