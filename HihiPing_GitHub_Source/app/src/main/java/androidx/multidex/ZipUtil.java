package androidx.multidex;

// Decompiled from: Landroidx/multidex/ZipUtil;
final class ZipUtil {

    // --- Static Fields ---
    private static final int BUFFER_SIZE;
    private static final int ENDHDR;
    private static final int ENDSIG;

     void ZipUtil() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static long computeCrcOfCentralDir(java.io.RandomAccessFile p0, androidx.multidex.ZipUtil$CentralDirectory p1) {
        v11 = p0;
        v12 = p1;
        v0 = new java.util.zip.CRC32();
        v0 = /* new java.util.zip.CRC32(); */ java.util.zip.CRC32.<init>(v0);
        v1 = v12.size; // long
        v3 = v12.offset; // long
        java.io.RandomAccessFile.seek(v11, v3, v4);
        v3 = 16384L;
        // static: java.lang.Math.min -> long
        result = java.lang.Math.min(v3, v4, v1, v2);
        v5 = result;
        v6 = (int) v5;
        v5 = 16384;
        v5 = new byte[v5];
        v7 = 0;
        // virtual: java.io.RandomAccessFile.read -> int
        result = java.io.RandomAccessFile.read(v11, v5, v7, v6);
        v6 = result;
        v8 = -1;
        if (v6 == v8) goto L_0072;
        java.util.zip.CRC32.update(v0, v5, v7, v6);
        v8 = (long) v6;
        v1 -= v8;
        v8 = 0L;
        v10 = cmp-long(v1, v8);
        if (v10 != null) goto L_005e;
        goto L_0072;
        // static: java.lang.Math.min -> long
        result = java.lang.Math.min(v3, v4, v1, v2);
        v8 = result;
        v6 = (int) v8;
        // virtual: java.io.RandomAccessFile.read -> int
        result = java.io.RandomAccessFile.read(v11, v5, v7, v6);
        v6 = result;
        goto L_0040;
        // virtual: java.util.zip.CRC32.getValue -> long
        result = java.util.zip.CRC32.getValue(v0);
        v3 = result;
        return v3;
    }

    static androidx.multidex.ZipUtil$CentralDirectory findCentralDirectory(java.io.RandomAccessFile p0) {
        v10 = p0;
        // virtual: java.io.RandomAccessFile.length -> long
        result = java.io.RandomAccessFile.length(v10);
        v0 = result;
        v2 = 22L;
        v0 -= v2;
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 < 0) goto L_00d8;
        v4 = 65536L;
        v4 = v0 - v4;
        v6 = cmp-long(v4, v2);
        if (v6 >= 0) goto L_0034;
        v4 = 0L;
        v2 = 101010256;
        // static: java.lang.Integer.reverseBytes -> int
        result = java.lang.Integer.reverseBytes(v2);
        v2 = result;
        java.io.RandomAccessFile.seek(v10, v0, v1);
        // virtual: java.io.RandomAccessFile.readInt -> int
        result = java.io.RandomAccessFile.readInt(v10);
        v3 = result;
        if (v3 != v2) goto L_00b6;
        v3 = 2;
        // virtual: java.io.RandomAccessFile.skipBytes -> int
        result = java.io.RandomAccessFile.skipBytes(v10, v3);
        // virtual: java.io.RandomAccessFile.skipBytes -> int
        result = java.io.RandomAccessFile.skipBytes(v10, v3);
        // virtual: java.io.RandomAccessFile.skipBytes -> int
        result = java.io.RandomAccessFile.skipBytes(v10, v3);
        // virtual: java.io.RandomAccessFile.skipBytes -> int
        result = java.io.RandomAccessFile.skipBytes(v10, v3);
        v3 = new androidx.multidex.ZipUtil$CentralDirectory();
        v3 = /* new androidx.multidex.ZipUtil$CentralDirectory(); */ androidx.multidex.ZipUtil$CentralDirectory.<init>(v3);
        // virtual: java.io.RandomAccessFile.readInt -> int
        result = java.io.RandomAccessFile.readInt(v10);
        v6 = result;
        // static: java.lang.Integer.reverseBytes -> int
        result = java.lang.Integer.reverseBytes(v6);
        v6 = result;
        v6 = (long) v6;
        v8 = 4294967295L;
        v6 &= v8;
        v3.size = v6; // long
        // virtual: java.io.RandomAccessFile.readInt -> int
        result = java.io.RandomAccessFile.readInt(v10);
        v6 = result;
        // static: java.lang.Integer.reverseBytes -> int
        result = java.lang.Integer.reverseBytes(v6);
        v6 = result;
        v6 = (long) v6;
        v6 &= v8;
        v3.offset = v6; // long
        return v3;
        v6 = 1L;
        v0 -= v6;
        v3 = cmp-long(v0, v4);
        if (v3 < 0) goto L_00c6;
        goto L_0042;
        v3 = new java.util.zip.ZipException();
        v6 = "End Of Central Directory signature not found";
        v3 = /* new java.util.zip.ZipException(v6); */ java.util.zip.ZipException.<init>(v3, v6);
        throw v3;
        v2 = new java.util.zip.ZipException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "File too short to be a zip file: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.io.RandomAccessFile.length -> long
        result = java.io.RandomAccessFile.length(v10);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.util.zip.ZipException(v3); */ java.util.zip.ZipException.<init>(v2, v3);
        throw v2;
    }

    static long getZipCrc(java.io.File p0) {
        v4 = p0;
        v0 = new java.io.RandomAccessFile();
        v1 = "r";
        v0 = /* new java.io.RandomAccessFile(v4, v1); */ java.io.RandomAccessFile.<init>(v0, v4, v1);
        // static: androidx.multidex.ZipUtil.findCentralDirectory -> androidx.multidex.ZipUtil$CentralDirectory
        result = androidx.multidex.ZipUtil.findCentralDirectory(v0);
        v1 = result;
        // static: androidx.multidex.ZipUtil.computeCrcOfCentralDir -> long
        result = androidx.multidex.ZipUtil.computeCrcOfCentralDir(v0, v1);
        v2 = result;
        java.io.RandomAccessFile.close(v0);
        return v2;
        v1 = exception;
        java.io.RandomAccessFile.close(v0);
        throw v1;
    }

}
