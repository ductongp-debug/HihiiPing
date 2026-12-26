package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/TypefaceCompatUtil;
public class TypefaceCompatUtil {

    // --- Static Fields ---
    private static java.lang.String CACHE_FILE_PREFIX;
    private static java.lang.String TAG;

    static {
        v0 = ".font";
        androidx.core.graphics.TypefaceCompatUtil.CACHE_FILE_PREFIX = v0; // static java.lang.String
        v0 = "TypefaceCompatUtil";
        androidx.core.graphics.TypefaceCompatUtil.TAG = v0; // static java.lang.String
        return;
    }

    private void TypefaceCompatUtil() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void closeQuietly(java.io.Closeable p0) {
        v1 = p0;
        if (v1 == null) goto L_0012;
        java.io.Closeable.close(v1);
        goto L_0012;
        v0 = exception;
        return;
    }

    public static java.nio.ByteBuffer copyToDirectBuffer(android.content.Context p0, android.content.res.Resources p1, int p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // static: androidx.core.graphics.TypefaceCompatUtil.getTempFile -> java.io.File
        result = androidx.core.graphics.TypefaceCompatUtil.getTempFile(v3);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_001c;
        return v1;
        // static: androidx.core.graphics.TypefaceCompatUtil.copyToFile -> boolean
        result = androidx.core.graphics.TypefaceCompatUtil.copyToFile(v0, v4, v5);
        v2 = result;
        if (v2 != null) goto L_0032;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return v1;
        // static: androidx.core.graphics.TypefaceCompatUtil.mmap -> java.nio.ByteBuffer
        result = androidx.core.graphics.TypefaceCompatUtil.mmap(v0);
        v1 = result;
        goto L_002a;
        v1 = exception;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        throw v1;
    }

    public static boolean copyToFile(java.io.File p0, android.content.res.Resources p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 0;
        // virtual: android.content.res.Resources.openRawResource -> java.io.InputStream
        result = android.content.res.Resources.openRawResource(v3, v4);
        v1 = result;
        v0 = v1;
        // static: androidx.core.graphics.TypefaceCompatUtil.copyToFile -> boolean
        result = androidx.core.graphics.TypefaceCompatUtil.copyToFile(v2, v0);
        v1 = result;
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v0);
        return v1;
        v1 = exception;
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v0);
        throw v1;
    }

    public static boolean copyToFile(java.io.File p0, java.io.InputStream p1) {
        v7 = p0;
        v8 = p1;
        v0 = 0;
        // static: android.os.StrictMode.allowThreadDiskWrites -> android.os.StrictMode$ThreadPolicy
        result = android.os.StrictMode.allowThreadDiskWrites();
        v1 = result;
        v2 = 0;
        v3 = new java.io.FileOutputStream();
        v3 = /* new java.io.FileOutputStream(v7, v2); */ java.io.FileOutputStream.<init>(v3, v7, v2);
        v0 = v3;
        v3 = 1024;
        v3 = new byte[v3];
        // virtual: java.io.InputStream.read -> int
        result = java.io.InputStream.read(v8, v3);
        v4 = result;
        v5 = v4;
        v6 = -1;
        if (v4 == v6) goto L_0040;
        java.io.FileOutputStream.write(v0, v3, v2, v5);
        goto L_0028;
        v2 = 1;
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v0);
        android.os.StrictMode.setThreadPolicy(v1);
        return v2;
        v2 = exception;
        goto L_009e;
        v3 = exception;
        v4 = "TypefaceCompatUtil";
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Error copying resource contents to temp file: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.io.IOException.getMessage -> java.lang.String
        result = java.io.IOException.getMessage(v3);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v5);
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v0);
        android.os.StrictMode.setThreadPolicy(v1);
        return v2;
        androidx.core.graphics.TypefaceCompatUtil.closeQuietly(v0);
        android.os.StrictMode.setThreadPolicy(v1);
        throw v2;
    }

    public static java.io.File getTempFile(android.content.Context p0) {
        v5 = p0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = ".font";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: android.os.Process.myPid -> int
        result = android.os.Process.myPid();
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "-";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: android.os.Process.myTid -> int
        result = android.os.Process.myTid();
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = 0;
        v2 = 100;
        if (v1 >= v2) goto L_00a2;
        v2 = new java.io.File();
        // virtual: android.content.Context.getCacheDir -> java.io.File
        result = android.content.Context.getCacheDir(v5);
        v3 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v2 = /* new java.io.File(v3, v4); */ java.io.File.<init>(v2, v3, v4);
        // virtual: java.io.File.createNewFile -> boolean
        result = java.io.File.createNewFile(v2);
        v3 = result;
        if (v3 == null) goto L_0098;
        return v2;
        goto L_009c;
        v3 = exception;
        v1 = v1 + 1;
        goto L_0052;
        v1 = 0;
        return v1;
    }

    public static java.nio.ByteBuffer mmap(android.content.Context p0, android.os.CancellationSignal p1, android.net.Uri p2) {
        v10 = p0;
        v11 = p1;
        v12 = p2;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v10);
        v0 = result;
        v1 = 0;
        v2 = "r";
        // virtual: android.content.ContentResolver.openFileDescriptor -> android.os.ParcelFileDescriptor
        result = android.content.ContentResolver.openFileDescriptor(v0, v12, v2, v11);
        v2 = result;
        if (v2 != null) goto L_0036;
        if (v2 == null) goto L_0034;
        android.os.ParcelFileDescriptor.close(v2);
        return v1;
        v3 = new java.io.FileInputStream();
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v2);
        v4 = result;
        v3 = /* new java.io.FileInputStream(v4); */ java.io.FileInputStream.<init>(v3, v4);
        // virtual: java.io.FileInputStream.getChannel -> java.nio.channels.FileChannel
        result = java.io.FileInputStream.getChannel(v3);
        v4 = result;
        // virtual: java.nio.channels.FileChannel.size -> long
        result = java.nio.channels.FileChannel.size(v4);
        v8 = result;
        v5 = java.nio.channels.FileChannel$MapMode.READ_ONLY; // static java.nio.channels.FileChannel$MapMode
        v6 = 0L;
        result = java.nio.channels.FileChannel.map(v4, v5, v6, v7, v8, v9); // java.nio.MappedByteBuffer
        v5 = result;
        java.io.FileInputStream.close(v3);
        if (v2 == null) goto L_0078;
        android.os.ParcelFileDescriptor.close(v2);
        return v5;
        v4 = exception;
        throw v4;
        v5 = exception;
        java.io.FileInputStream.close(v3);
        goto L_0090;
        v6 = exception;
        java.lang.Throwable.addSuppressed(v4, v6);
        throw v5;
        v3 = exception;
        throw v3;
        v4 = exception;
        if (v2 == null) goto L_00ac;
        android.os.ParcelFileDescriptor.close(v2);
        goto L_00ac;
        v5 = exception;
        java.lang.Throwable.addSuppressed(v3, v5);
        throw v4;
        v2 = exception;
        return v1;
    }

    private static java.nio.ByteBuffer mmap(java.io.File p0) {
        v7 = p0;
        v0 = new java.io.FileInputStream();
        v0 = /* new java.io.FileInputStream(v7); */ java.io.FileInputStream.<init>(v0, v7);
        // virtual: java.io.FileInputStream.getChannel -> java.nio.channels.FileChannel
        result = java.io.FileInputStream.getChannel(v0);
        v1 = result;
        // virtual: java.nio.channels.FileChannel.size -> long
        result = java.nio.channels.FileChannel.size(v1);
        v5 = result;
        v2 = java.nio.channels.FileChannel$MapMode.READ_ONLY; // static java.nio.channels.FileChannel$MapMode
        v3 = 0L;
        result = java.nio.channels.FileChannel.map(v1, v2, v3, v4, v5, v6); // java.nio.MappedByteBuffer
        v2 = result;
        java.io.FileInputStream.close(v0);
        return v2;
        v1 = exception;
        throw v1;
        v2 = exception;
        java.io.FileInputStream.close(v0);
        goto L_004c;
        v3 = exception;
        java.lang.Throwable.addSuppressed(v1, v3);
        throw v2;
        v0 = exception;
        v1 = 0;
        return v1;
    }

}
