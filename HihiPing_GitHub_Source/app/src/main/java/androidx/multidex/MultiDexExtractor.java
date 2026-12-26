package androidx.multidex;

// Decompiled from: Landroidx/multidex/MultiDexExtractor;
final class MultiDexExtractor implements java.io.Closeable {

    // --- Static Fields ---
    private static final int BUFFER_SIZE;
    private static java.lang.String DEX_PREFIX;
    static java.lang.String DEX_SUFFIX;
    private static java.lang.String EXTRACTED_NAME_EXT;
    static java.lang.String EXTRACTED_SUFFIX;
    private static java.lang.String KEY_CRC;
    private static java.lang.String KEY_DEX_CRC;
    private static java.lang.String KEY_DEX_NUMBER;
    private static java.lang.String KEY_DEX_TIME;
    private static java.lang.String KEY_TIME_STAMP;
    private static java.lang.String LOCK_FILENAME;
    private static final int MAX_EXTRACT_ATTEMPTS;
    private static final long NO_VALUE;
    private static java.lang.String PREFS_FILE;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final java.nio.channels.FileLock cacheLock;
    private final java.io.File dexDir;
    private final java.nio.channels.FileChannel lockChannel;
    private final java.io.RandomAccessFile lockRaf;
    private final java.io.File sourceApk;
    private final long sourceCrc;

    static {
        v0 = "classes";
        androidx.multidex.MultiDexExtractor.DEX_PREFIX = v0; // static java.lang.String
        v0 = ".dex";
        androidx.multidex.MultiDexExtractor.DEX_SUFFIX = v0; // static java.lang.String
        v0 = ".classes";
        androidx.multidex.MultiDexExtractor.EXTRACTED_NAME_EXT = v0; // static java.lang.String
        v0 = ".zip";
        androidx.multidex.MultiDexExtractor.EXTRACTED_SUFFIX = v0; // static java.lang.String
        v0 = "crc";
        androidx.multidex.MultiDexExtractor.KEY_CRC = v0; // static java.lang.String
        v0 = "dex.crc.";
        androidx.multidex.MultiDexExtractor.KEY_DEX_CRC = v0; // static java.lang.String
        v0 = "dex.number";
        androidx.multidex.MultiDexExtractor.KEY_DEX_NUMBER = v0; // static java.lang.String
        v0 = "dex.time.";
        androidx.multidex.MultiDexExtractor.KEY_DEX_TIME = v0; // static java.lang.String
        v0 = "timestamp";
        androidx.multidex.MultiDexExtractor.KEY_TIME_STAMP = v0; // static java.lang.String
        v0 = "MultiDex.lock";
        androidx.multidex.MultiDexExtractor.LOCK_FILENAME = v0; // static java.lang.String
        v0 = "multidex.version";
        androidx.multidex.MultiDexExtractor.PREFS_FILE = v0; // static java.lang.String
        v0 = "MultiDex";
        androidx.multidex.MultiDexExtractor.TAG = v0; // static java.lang.String
        return;
    }

     void MultiDexExtractor(java.io.File p0, java.io.File p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new java.lang.Object(); */ java.lang.Object.<init>(v5);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "MultiDexExtractor(";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v6);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v7);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "MultiDex";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        v5.sourceApk = v6; // java.io.File
        v5.dexDir = v7; // java.io.File
        // static: androidx.multidex.MultiDexExtractor.getZipCrc -> long
        result = androidx.multidex.MultiDexExtractor.getZipCrc(v6);
        v2 = result;
        v5.sourceCrc = v2; // long
        v0 = new java.io.File();
        v2 = "MultiDex.lock";
        v0 = /* new java.io.File(v7, v2); */ java.io.File.<init>(v0, v7, v2);
        v2 = new java.io.RandomAccessFile();
        v3 = "rw";
        v2 = /* new java.io.RandomAccessFile(v0, v3); */ java.io.RandomAccessFile.<init>(v2, v0, v3);
        v5.lockRaf = v2; // java.io.RandomAccessFile
        // virtual: java.io.RandomAccessFile.getChannel -> java.nio.channels.FileChannel
        result = java.io.RandomAccessFile.getChannel(v2);
        v2 = result;
        v5.lockChannel = v2; // java.nio.channels.FileChannel
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Blocking on lock ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3);
        // virtual: java.nio.channels.FileChannel.lock -> java.nio.channels.FileLock
        result = java.nio.channels.FileChannel.lock(v2);
        v2 = result;
        v5.cacheLock = v2; // java.nio.channels.FileLock
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " locked";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
        v1 = exception;
        goto L_0134;
        v1 = exception;
        goto L_0134;
        v1 = exception;
        v2 = v5.lockChannel; // java.nio.channels.FileChannel
        androidx.multidex.MultiDexExtractor.closeQuietly(v2);
        throw v1;
        v1 = exception;
        goto L_014c;
        v1 = exception;
        goto L_014c;
        v1 = exception;
        v2 = v5.lockRaf; // java.io.RandomAccessFile
        androidx.multidex.MultiDexExtractor.closeQuietly(v2);
        throw v1;
    }

    private void clearDexDir() {
        v8 = this;
        v0 = v8.dexDir; // java.io.File
        v1 = new androidx.multidex.MultiDexExtractor$1();
        v1 = /* new androidx.multidex.MultiDexExtractor$1(v8); */ androidx.multidex.MultiDexExtractor$1.<init>(v1, v8);
        // virtual: java.io.File.listFiles -> java.io.File[]
        result = java.io.File.listFiles(v0, v1);
        v0 = result;
        v1 = "MultiDex";
        if (v0 != null) goto L_0068;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Failed to list secondary dex dir content (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v8.dexDir; // java.io.File
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ").";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        return;
        v2 = v0.length;
        v3 = 0;
        if (v3 >= v2) goto L_013a;
        v4 = v0[v0];
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Trying to delete old file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " of size ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.io.File.length -> long
        result = java.io.File.length(v4);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v5);
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v4);
        v5 = result;
        if (v5 != null) goto L_0100;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Failed to delete old file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v5);
        goto L_0132;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Deleted old file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v5);
        v3 = v3 + 1;
        goto L_006c;
        return;
    }

    private static void closeQuietly(java.io.Closeable p0) {
        v3 = p0;
        java.io.Closeable.close(v3);
        goto L_0020;
        v0 = exception;
        v1 = "MultiDex";
        v2 = "Failed to close resource";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return;
    }

    private static void extract(java.util.zip.ZipFile p0, java.util.zip.ZipEntry p1, java.io.File p2, java.lang.String p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: java.util.zip.ZipFile.getInputStream -> java.io.InputStream
        result = java.util.zip.ZipFile.getInputStream(v8, v9);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "tmp-";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // virtual: java.io.File.getParentFile -> java.io.File
        result = java.io.File.getParentFile(v10);
        v3 = result;
        v4 = ".zip";
        // static: java.io.File.createTempFile -> java.io.File
        result = java.io.File.createTempFile(v2, v4, v3);
        v2 = result;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Extracting ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v2);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "MultiDex";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v4, v3);
        v3 = new java.util.zip.ZipOutputStream();
        v5 = new java.io.BufferedOutputStream();
        v6 = new java.io.FileOutputStream();
        v6 = /* new java.io.FileOutputStream(v2); */ java.io.FileOutputStream.<init>(v6, v2);
        v5 = /* new java.io.BufferedOutputStream(v6); */ java.io.BufferedOutputStream.<init>(v5, v6);
        v3 = /* new java.util.zip.ZipOutputStream(v5); */ java.util.zip.ZipOutputStream.<init>(v3, v5);
        v1 = v3;
        v3 = new java.util.zip.ZipEntry();
        v5 = "classes.dex";
        v3 = /* new java.util.zip.ZipEntry(v5); */ java.util.zip.ZipEntry.<init>(v3, v5);
        // virtual: java.util.zip.ZipEntry.getTime -> long
        result = java.util.zip.ZipEntry.getTime(v9);
        v5 = result;
        java.util.zip.ZipEntry.setTime(v3, v5, v6);
        java.util.zip.ZipOutputStream.putNextEntry(v1, v3);
        v5 = 16384;
        v5 = new byte[v5];
        // virtual: java.io.InputStream.read -> int
        result = java.io.InputStream.read(v0, v5);
        v6 = result;
        v7 = -1;
        if (v6 == v7) goto L_00fa;
        v7 = 0;
        java.util.zip.ZipOutputStream.write(v1, v5, v7, v6);
        // virtual: java.io.InputStream.read -> int
        result = java.io.InputStream.read(v0, v5);
        v7 = result;
        v6 = v7;
        goto L_00e0;
        java.util.zip.ZipOutputStream.closeEntry(v1);
        java.util.zip.ZipOutputStream.close(v1);
        // virtual: java.io.File.setReadOnly -> boolean
        result = java.io.File.setReadOnly(v2);
        v3 = result;
        if (v3 == null) goto L_01c0;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v5 = "Renaming to ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v10);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v4, v3);
        // virtual: java.io.File.renameTo -> boolean
        result = java.io.File.renameTo(v2, v10);
        v3 = result;
        if (v3 == null) goto L_0162;
        androidx.multidex.MultiDexExtractor.closeQuietly(v0);
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v2);
        return;
        v3 = new java.io.IOException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Failed to rename \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.io.File.getAbsolutePath -> java.lang.String
        result = java.io.File.getAbsolutePath(v2);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = "\" to \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.io.File.getAbsolutePath -> java.lang.String
        result = java.io.File.getAbsolutePath(v10);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = "\"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.io.IOException(v4); */ java.io.IOException.<init>(v3, v4);
        throw v3;
        v3 = new java.io.IOException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Failed to mark readonly \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.io.File.getAbsolutePath -> java.lang.String
        result = java.io.File.getAbsolutePath(v2);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = "\" (tmp of \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.io.File.getAbsolutePath -> java.lang.String
        result = java.io.File.getAbsolutePath(v10);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = "\")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.io.IOException(v4); */ java.io.IOException.<init>(v3, v4);
        throw v3;
        v3 = exception;
        java.util.zip.ZipOutputStream.close(v1);
        throw v3;
        v3 = exception;
        androidx.multidex.MultiDexExtractor.closeQuietly(v0);
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v2);
        throw v3;
    }

    private static android.content.SharedPreferences getMultiDexPreferences(android.content.Context p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 11;
        if (v0 >= v1) goto L_0014;
        v0 = 0;
        goto L_0016;
        v0 = 4;
        v1 = "multidex.version";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v2, v1, v0);
        v0 = result;
        return v0;
    }

    private static long getTimeStamp(java.io.File p0) {
        v5 = p0;
        // virtual: java.io.File.lastModified -> long
        result = java.io.File.lastModified(v5);
        v0 = result;
        v2 = -1L;
        v4 = cmp-long(v0, v2);
        if (v4 != null) goto L_001e;
        v2 = 1L;
        v0 -= v2;
        return v0;
    }

    private static long getZipCrc(java.io.File p0) {
        v5 = p0;
        // static: androidx.multidex.ZipUtil.getZipCrc -> long
        result = androidx.multidex.ZipUtil.getZipCrc(v5);
        v0 = result;
        v2 = -1L;
        v4 = cmp-long(v0, v2);
        if (v4 != null) goto L_001e;
        v2 = 1L;
        v0 -= v2;
        return v0;
    }

    private static boolean isModified(android.content.Context p0, java.io.File p1, long p2, java.lang.String p3) {
        v8 = p0;
        v9 = p1;
        v10 = v0;
        v12 = p3;
        // static: androidx.multidex.MultiDexExtractor.getMultiDexPreferences -> android.content.SharedPreferences
        result = androidx.multidex.MultiDexExtractor.getMultiDexPreferences(v8);
        v0 = result;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v12);
        v2 = "timestamp";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = -1L;
        // interface: android.content.SharedPreferences.getLong -> long
        result = android.content.SharedPreferences.getLong(v0, v1, v2, v3);
        v4 = result;
        // static: androidx.multidex.MultiDexExtractor.getTimeStamp -> long
        result = androidx.multidex.MultiDexExtractor.getTimeStamp(v9);
        v6 = result;
        v1 = cmp-long(v4, v6);
        if (v1 != null) goto L_0092;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v12);
        v4 = "crc";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // interface: android.content.SharedPreferences.getLong -> long
        result = android.content.SharedPreferences.getLong(v0, v1, v2, v3);
        v1 = result;
        v3 = cmp-long(v1, v10);
        if (v3 == null) goto L_008e;
        goto L_0092;
        v1 = 0;
        goto L_0094;
        v1 = 1;
        return v1;
    }

    private java.util.List loadExistingExtractions(android.content.Context p0, java.lang.String p1) {
        v18 = this;
        v19 = p0;
        v20 = p1;
        v0 = v18;
        v1 = v20;
        v2 = "MultiDex";
        v3 = "loading existing secondary dex files";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = v0.sourceApk; // java.io.File
        // virtual: java.io.File.getName -> java.lang.String
        result = java.io.File.getName(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ".classes";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        result = androidx.multidex.MultiDexExtractor.getMultiDexPreferences(v19); // android.content.SharedPreferences
        v3 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        v5 = "dex.number";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v5 = 1;
        // interface: android.content.SharedPreferences.getInt -> int
        result = android.content.SharedPreferences.getInt(v3, v4, v5);
        v4 = result;
        v5 = new java.util.ArrayList();
        v6 = v4 + -1;
        v5 = /* new java.util.ArrayList(v6); */ java.util.ArrayList.<init>(v5, v6);
        v6 = 2;
        if (v6 > v4) goto L_026a;
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v6);
        v8 = ".zip";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v7 = result;
        v8 = new androidx.multidex.MultiDexExtractor$ExtractedDex();
        v9 = v0.dexDir; // java.io.File
        v8 = /* new androidx.multidex.MultiDexExtractor$ExtractedDex(v9, v7); */ androidx.multidex.MultiDexExtractor$ExtractedDex.<init>(v8, v9, v7);
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.isFile -> boolean
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.isFile(v8);
        v9 = result;
        if (v9 == null) goto L_0224;
        // static: androidx.multidex.MultiDexExtractor.getZipCrc -> long
        result = androidx.multidex.MultiDexExtractor.getZipCrc(v8);
        v9 = result;
        v8.crc = v9; // long
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v1);
        v10 = "dex.crc.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        v10 = -1L;
        // interface: android.content.SharedPreferences.getLong -> long
        result = android.content.SharedPreferences.getLong(v3, v9, v10, v11);
        v12 = result;
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v1);
        v14 = "dex.time.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v14);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        // interface: android.content.SharedPreferences.getLong -> long
        result = android.content.SharedPreferences.getLong(v3, v9, v10, v11);
        v9 = result;
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.lastModified -> long
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.lastModified(v8);
        v14 = result;
        v11 = cmp-long(v9, v14);
        if (v11 != null) goto L_0190;
        v11 = v2;
        v16 = v3;
        v2 = v8.crc; // long
        v17 = cmp-long(v12, v2);
        if (v17 != null) goto L_0196;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v5, v8);
        v6 = v6 + 1;
        v2 = v11;
        v3 = v16;
        goto L_009c;
        v11 = v2;
        v16 = v3;
        v2 = new java.io.IOException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v0 = "Invalid extracted dex: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v8);
        v0 = " (key \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v0 = "\"), expected modification time: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v9, v10);
        v0 = ", modification time: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v14, v15);
        v0 = ", expected crc: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v12, v13);
        v0 = ", file crc: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        v0 = v8.crc; // long
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v2 = /* new java.io.IOException(v0); */ java.io.IOException.<init>(v2, v0);
        throw v2;
        v11 = v2;
        v0 = new java.io.IOException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Missing extracted secondary dex file '";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.getPath -> java.lang.String
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.getPath(v8);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "'";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.io.IOException(v1); */ java.io.IOException.<init>(v0, v1);
        throw v0;
        return v5;
    }

    private java.util.List performExtractions() {
        v16 = this;
        v1 = v16;
        v2 = ".dex";
        v3 = "Failed to close resource";
        v4 = "classes";
        v5 = "MultiDex";
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v6 = v1.sourceApk; // java.io.File
        // virtual: java.io.File.getName -> java.lang.String
        result = java.io.File.getName(v6);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        v6 = ".classes";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v6 = result;
        androidx.multidex.MultiDexExtractor.clearDexDir(v16);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v7 = v0;
        v0 = new java.util.zip.ZipFile();
        v8 = v1.sourceApk; // java.io.File
        v0 = /* new java.util.zip.ZipFile(v8); */ java.util.zip.ZipFile.<init>(v0, v8);
        v8 = v0;
        v0 = 2;
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        // virtual: java.util.zip.ZipFile.getEntry -> java.util.zip.ZipEntry
        result = java.util.zip.ZipFile.getEntry(v8, v9);
        v9 = result;
        v10 = v9;
        v9 = v0;
        if (v10 == null) goto L_02f8;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v9);
        v11 = ".zip";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v11 = v0;
        v0 = new androidx.multidex.MultiDexExtractor$ExtractedDex();
        v12 = v1.dexDir; // java.io.File
        v0 = /* new androidx.multidex.MultiDexExtractor$ExtractedDex(v12, v11); */ androidx.multidex.MultiDexExtractor$ExtractedDex.<init>(v0, v12, v11);
        v12 = v0;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v7, v12);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v13 = "Extraction is needed for file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v13);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v5, v0);
        v0 = 0;
        v13 = 0;
        v14 = 3;
        if (v0 >= v14) goto L_0262;
        if (v13 != null) goto L_0262;
        v14 = v0 + 1;
        androidx.multidex.MultiDexExtractor.extract(v8, v10, v12, v6);
        // static: androidx.multidex.MultiDexExtractor.getZipCrc -> long
        result = androidx.multidex.MultiDexExtractor.getZipCrc(v12);
        v0 = result;
        v12.crc = v0; // long
        v0 = 1;
        v13 = v0;
        goto L_0176;
        v0 = exception;
        v1 = 0;
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        v15 = "Failed to read crc from ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v15);
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.getAbsolutePath -> java.lang.String
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.getAbsolutePath(v12);
        v15 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v15);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v13 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v5, v13, v0);
        v13 = v1;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Extraction ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        if (v13 == null) goto L_0198;
        v1 = "succeeded";
        goto L_019e;
        v1 = "failed";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " '";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.getAbsolutePath -> java.lang.String
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.getAbsolutePath(v12);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "': length ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v10;
        v15 = v11;
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.length -> long
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.length(v12);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10, v11);
        v10 = " - crc: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        v10 = v12.crc; // long
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v5, v0);
        if (v13 != null) goto L_0254;
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.delete -> boolean
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.delete(v12);
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.exists -> boolean
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.exists(v12);
        v0 = result;
        if (v0 == null) goto L_0254;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v10 = "Failed to delete corrupted secondary dex '";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.getPath -> java.lang.String
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.getPath(v12);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        v10 = "'";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v5, v0);
        v10 = v1;
        v0 = v14;
        v11 = v15;
        v1 = v16;
        goto L_0118;
        v1 = v10;
        v15 = v11;
        if (v13 == null) goto L_02a2;
        v9 = v9 + 1;
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v10 = result;
        // virtual: java.util.zip.ZipFile.getEntry -> java.util.zip.ZipEntry
        result = java.util.zip.ZipFile.getEntry(v8, v10);
        v10 = result;
        v1 = v16;
        goto L_00a4;
        v2 = new java.io.IOException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v10 = "Could not create zip file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.getAbsolutePath -> java.lang.String
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.getAbsolutePath(v12);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        v10 = " for secondary dex (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v9);
        v10 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v2 = /* new java.io.IOException(v4); */ java.io.IOException.<init>(v2, v4);
        throw v2;
        v1 = v10;
        java.util.zip.ZipFile.close(v8);
        goto L_0310;
        v0 = exception;
        v1 = v0;
        v0 = v1;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v5, v3, v0);
        return v7;
        v0 = exception;
        v1 = v0;
        java.util.zip.ZipFile.close(v8);
        goto L_032a;
        v0 = exception;
        v2 = v0;
        v0 = v2;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v5, v3, v0);
        throw v1;
    }

    private static void putStoredApkInfo(android.content.Context p0, java.lang.String p1, long p2, long p3, java.util.List p4) {
        v8 = p0;
        v9 = p1;
        v10 = v0;
        v12 = v0;
        v14 = p4;
        // static: androidx.multidex.MultiDexExtractor.getMultiDexPreferences -> android.content.SharedPreferences
        result = androidx.multidex.MultiDexExtractor.getMultiDexPreferences(v8);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v9);
        v3 = "timestamp";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // interface: android.content.SharedPreferences$Editor.putLong -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putLong(v1, v2, v10, v11);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v9);
        v3 = "crc";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // interface: android.content.SharedPreferences$Editor.putLong -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putLong(v1, v2, v12, v13);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v9);
        v3 = "dex.number";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v14);
        v3 = result;
        v3 = v3 + 1;
        // interface: android.content.SharedPreferences$Editor.putInt -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putInt(v1, v2, v3);
        v2 = 2;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v14);
        v3 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v4 = result;
        if (v4 == null) goto L_0144;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v4 = result;
        v4 = (androidx.multidex.MultiDexExtractor$ExtractedDex) v0;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v9);
        v6 = "dex.crc.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v6 = v4.crc; // long
        // interface: android.content.SharedPreferences$Editor.putLong -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putLong(v1, v5, v6, v7);
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v9);
        v6 = "dex.time.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // virtual: androidx.multidex.MultiDexExtractor$ExtractedDex.lastModified -> long
        result = androidx.multidex.MultiDexExtractor$ExtractedDex.lastModified(v4);
        v6 = result;
        // interface: android.content.SharedPreferences$Editor.putLong -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putLong(v1, v5, v6, v7);
        v2 = v2 + 1;
        goto L_00b8;
        // interface: android.content.SharedPreferences$Editor.commit -> boolean
        result = android.content.SharedPreferences$Editor.commit(v1);
        return;
    }

    public void method_28486() {
        v1 = this;
        v0 = v1.cacheLock; // java.nio.channels.FileLock
        java.nio.channels.FileLock.release(v0);
        v0 = v1.lockChannel; // java.nio.channels.FileChannel
        java.nio.channels.FileChannel.close(v0);
        v0 = v1.lockRaf; // java.io.RandomAccessFile
        java.io.RandomAccessFile.close(v0);
        return;
    }

     void method_28493() {
        v10 = this;
        v11 = v18;
        v12 = v19;
        v13 = v20;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "MultiDexExtractor.load(";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v10.sourceApk; // java.io.File
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v13);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v12);
        v1 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "MultiDex";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        v0 = v10.cacheLock; // java.nio.channels.FileLock
        // virtual: java.nio.channels.FileLock.isValid -> boolean
        result = java.nio.channels.FileLock.isValid(v0);
        v0 = result;
        if (v0 == null) goto L_0160;
        if (v13 != null) goto L_00de;
        v0 = v10.sourceApk; // java.io.File
        v2 = v10.sourceCrc; // long
        // static: androidx.multidex.MultiDexExtractor.isModified -> boolean
        result = androidx.multidex.MultiDexExtractor.isModified(v11, v0, v2, v3, v12);
        v0 = result;
        if (v0 != null) goto L_00de;
        // direct: androidx.multidex.MultiDexExtractor.loadExistingExtractions -> java.util.List
        result = androidx.multidex.MultiDexExtractor.loadExistingExtractions(v10, v11, v12);
        v0 = result;
        goto L_0120;
        v0 = exception;
        v2 = "Failed to reload existing extracted secondary dex files, falling back to fresh extraction";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        // direct: androidx.multidex.MultiDexExtractor.performExtractions -> java.util.List
        result = androidx.multidex.MultiDexExtractor.performExtractions(v10);
        v2 = result;
        v3 = v10.sourceApk; // java.io.File
        // static: androidx.multidex.MultiDexExtractor.getTimeStamp -> long
        result = androidx.multidex.MultiDexExtractor.getTimeStamp(v3);
        v5 = result;
        v7 = v10.sourceCrc; // long
        v3 = v11;
        v4 = v12;
        v9 = v2;
        androidx.multidex.MultiDexExtractor.putStoredApkInfo(v3, v4, v5, v6, v7, v8, v9);
        v0 = v2;
        goto L_0120;
        if (v13 == null) goto L_00f0;
        v0 = "Forced extraction must be performed.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        goto L_00fc;
        v0 = "Detected that extraction must be performed.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        // direct: androidx.multidex.MultiDexExtractor.performExtractions -> java.util.List
        result = androidx.multidex.MultiDexExtractor.performExtractions(v10);
        v0 = result;
        v2 = v10.sourceApk; // java.io.File
        // static: androidx.multidex.MultiDexExtractor.getTimeStamp -> long
        result = androidx.multidex.MultiDexExtractor.getTimeStamp(v2);
        v4 = result;
        v6 = v10.sourceCrc; // long
        v2 = v11;
        v3 = v12;
        v8 = v0;
        androidx.multidex.MultiDexExtractor.putStoredApkInfo(v2, v3, v4, v5, v6, v7, v8);
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "load found ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " secondary dex files";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "MultiDexExtractor was closed";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

}
