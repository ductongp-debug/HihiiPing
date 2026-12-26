package androidx.core.content;

// Decompiled from: Landroidx/core/content/ContentResolverCompat;
public final class ContentResolverCompat {


    private void ContentResolverCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.database.Cursor query(android.content.ContentResolver p0, android.net.Uri p1, java.lang.String[] p2, java.lang.String p3, java.lang.String[] p4, java.lang.String p5, androidx.core.os.CancellationSignal p6) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        v14 = p6;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0072;
        if (v14 == null) goto L_003a;
        // virtual: androidx.core.os.CancellationSignal.getCancellationSignalObject -> java.lang.Object
        result = androidx.core.os.CancellationSignal.getCancellationSignalObject(v14);
        v0 = result;
        goto L_003c;
        v0 = exception;
        goto L_005c;
        v0 = 0;
        v0 = (android.os.CancellationSignal) v0;
        v7 = v0;
        v7 = (android.os.CancellationSignal) v0;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        result = android.content.ContentResolver.query(v1, v2, v3, v4, v5, v6, v7); // android.database.Cursor
        v0 = result;
        return v0;
        v1 = (v0 instanceof android.os.OperationCanceledException) ? 1 : 0;
        if (v1 == null) goto L_0070;
        v1 = new androidx.core.os.OperationCanceledException();
        v1 = /* new androidx.core.os.OperationCanceledException(); */ androidx.core.os.OperationCanceledException.<init>(v1);
        throw v1;
        throw v0;
        if (v14 == null) goto L_007c;
        androidx.core.os.CancellationSignal.throwIfCanceled(v14);
        result = android.content.ContentResolver.query(v8, v9, v10, v11, v12, v13); // android.database.Cursor
        v0 = result;
        return v0;
    }

}
