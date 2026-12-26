package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/TypefaceCompatApi21Impl;
 class TypefaceCompatApi21Impl extends androidx.core.graphics.TypefaceCompatBaseImpl {

    // --- Static Fields ---
    private static java.lang.String TAG;

    static {
        v0 = "TypefaceCompatApi21Impl";
        androidx.core.graphics.TypefaceCompatApi21Impl.TAG = v0; // static java.lang.String
        return;
    }

     void TypefaceCompatApi21Impl() {
        v0 = this;
        v0 = /* new androidx.core.graphics.TypefaceCompatBaseImpl(); */ androidx.core.graphics.TypefaceCompatBaseImpl.<init>(v0);
        return;
    }

    private java.io.File getFile(android.os.ParcelFileDescriptor p0) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "/proc/self/fd/";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: android.os.ParcelFileDescriptor.getFd -> int
        result = android.os.ParcelFileDescriptor.getFd(v4);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.system.Os.readlink -> java.lang.String
        result = android.system.Os.readlink(v1);
        v1 = result;
        // static: android.system.Os.stat -> android.system.StructStat
        result = android.system.Os.stat(v1);
        v2 = result;
        v2 = v2.st_mode; // int
        // static: android.system.OsConstants.S_ISREG -> boolean
        result = android.system.OsConstants.S_ISREG(v2);
        v2 = result;
        if (v2 == null) goto L_0062;
        v2 = new java.io.File();
        v2 = /* new java.io.File(v1); */ java.io.File.<init>(v2, v1);
        return v2;
        return v0;
        v1 = exception;
        return v0;
    }

    public void setVisibility(int p0) {
        v9 = this;
        v10 = p0;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        v0 = v12.length;
        v1 = 0;
        v2 = 1;
        if (v0 >= v2) goto L_0020;
        return v1;
        // virtual: androidx.core.graphics.TypefaceCompatApi21Impl.findBestInfo -> androidx.core.provider.FontsContractCompat$FontInfo
        result = androidx.core.graphics.TypefaceCompatApi21Impl.findBestInfo(v9, v12, v13);
        v0 = result;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v10);
        v2 = result;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getUri -> android.net.Uri
        result = androidx.core.provider.FontsContractCompat$FontInfo.getUri(v0);
        v3 = result;
        v4 = "r";
        // virtual: android.content.ContentResolver.openFileDescriptor -> android.os.ParcelFileDescriptor
        result = android.content.ContentResolver.openFileDescriptor(v2, v3, v4, v11);
        v3 = result;
        // direct: androidx.core.graphics.TypefaceCompatApi21Impl.getFile -> java.io.File
        result = androidx.core.graphics.TypefaceCompatApi21Impl.getFile(v9, v3);
        v4 = result;
        if (v4 == null) goto L_0078;
        // virtual: java.io.File.canRead -> boolean
        result = java.io.File.canRead(v4);
        v5 = result;
        if (v5 != null) goto L_0064;
        goto L_0078;
        // static: android.graphics.Typeface.createFromFile -> android.graphics.Typeface
        result = android.graphics.Typeface.createFromFile(v4);
        v5 = result;
        if (v3 == null) goto L_0076;
        android.os.ParcelFileDescriptor.close(v3);
        return v5;
        v5 = new java.io.FileInputStream();
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v3);
        v6 = result;
        v5 = /* new java.io.FileInputStream(v6); */ java.io.FileInputStream.<init>(v5, v6);
        // super: androidx.core.graphics.TypefaceCompatBaseImpl.createFromInputStream -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatBaseImpl.createFromInputStream(v9, v10, v5);
        v6 = result;
        java.io.FileInputStream.close(v5);
        if (v3 == null) goto L_00a2;
        android.os.ParcelFileDescriptor.close(v3);
        return v6;
        v6 = exception;
        throw v6;
        v7 = exception;
        java.io.FileInputStream.close(v5);
        goto L_00ba;
        v8 = exception;
        java.lang.Throwable.addSuppressed(v6, v8);
        throw v7;
        v4 = exception;
        throw v4;
        v5 = exception;
        if (v3 == null) goto L_00d6;
        android.os.ParcelFileDescriptor.close(v3);
        goto L_00d6;
        v6 = exception;
        java.lang.Throwable.addSuppressed(v4, v6);
        throw v5;
        v3 = exception;
        return v1;
    }

}
