package androidx.core.util;

// Decompiled from: Landroidx/core/util/AtomicFile;
public class AtomicFile {


    // --- Instance Fields ---
    private final java.io.File mBackupName;
    private final java.io.File mBaseName;

    public void AtomicFile(java.io.File p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        v3.mBaseName = v4; // java.io.File
        v0 = new java.io.File();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ".bak";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.io.File(v1); */ java.io.File.<init>(v0, v1);
        v3.mBackupName = v0; // java.io.File
        return;
    }

    private static boolean sync(java.io.FileOutputStream p0) {
        v1 = p0;
        // virtual: java.io.FileOutputStream.getFD -> java.io.FileDescriptor
        result = java.io.FileOutputStream.getFD(v1);
        v0 = result;
        java.io.FileDescriptor.sync(v0);
        v0 = 1;
        return v0;
        v0 = exception;
        v0 = 0;
        return v0;
    }

    public void AtomicFile(com.hihidev.dev.FloatingService$SrcVipButtonTouchListener p0, com.hihidev.dev.FloatingService p1, android.widget.TextView p2, int p3) {
        v1 = this;
        v0 = v1.mBaseName; // java.io.File
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        v0 = v1.mBackupName; // java.io.File
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        return;
    }

    public void run() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_0046;
        // static: androidx.core.util.AtomicFile.sync -> boolean
        result = androidx.core.util.AtomicFile.sync(v4);
        java.io.FileOutputStream.close(v4);
        v0 = v3.mBaseName; // java.io.File
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        v0 = v3.mBackupName; // java.io.File
        v1 = v3.mBaseName; // java.io.File
        // virtual: java.io.File.renameTo -> boolean
        result = java.io.File.renameTo(v0, v1);
        goto L_0046;
        v0 = exception;
        v1 = "AtomicFile";
        v2 = "failWrite: Got exception:";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return;
    }

    public void AtomicFile(com.hihidev.dev.FloatingService p0, android.view.WindowManager$LayoutParams p1, android.widget.TextView p2, int p3) {
        v3 = this;
        v4 = p0;
        if (v4 == null) goto L_0038;
        // static: androidx.core.util.AtomicFile.sync -> boolean
        result = androidx.core.util.AtomicFile.sync(v4);
        java.io.FileOutputStream.close(v4);
        v0 = v3.mBackupName; // java.io.File
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        goto L_0038;
        v0 = exception;
        v1 = "AtomicFile";
        v2 = "finishWrite: Got exception:";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return;
    }

    public boolean access$3702(com.hihidev.dev.FloatingService$SrcVipButtonTouchListener p0, boolean p1) {
        v1 = this;
        v0 = v1.mBaseName; // java.io.File
        return v0;
    }

    public boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        v2 = this;
        v0 = v2.mBackupName; // java.io.File
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mBaseName; // java.io.File
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        v0 = v2.mBackupName; // java.io.File
        v1 = v2.mBaseName; // java.io.File
        // virtual: java.io.File.renameTo -> boolean
        result = java.io.File.renameTo(v0, v1);
        v0 = new java.io.FileInputStream();
        v1 = v2.mBaseName; // java.io.File
        v0 = /* new java.io.FileInputStream(v1); */ java.io.FileInputStream.<init>(v0, v1);
        return v0;
    }

    public void AtomicFile(java.lang.String p0, float p1, float p2, int p3) {
        v7 = this;
        // virtual: androidx.core.util.AtomicFile.openRead -> java.io.FileInputStream
        result = androidx.core.util.AtomicFile.openRead(v7);
        v0 = result;
        v1 = 0;
        // virtual: java.io.FileInputStream.available -> int
        result = java.io.FileInputStream.available(v0);
        v2 = result;
        v3 = new byte[v2];
        v4 = v3.length;
        v4 -= v1;
        // virtual: java.io.FileInputStream.read -> int
        result = java.io.FileInputStream.read(v0, v3, v1, v4);
        v4 = result;
        if (v4 > 0) goto L_0034;
        java.io.FileInputStream.close(v0);
        return v3;
        v1 += v4;
        // virtual: java.io.FileInputStream.available -> int
        result = java.io.FileInputStream.available(v0);
        v5 = result;
        v2 = v5;
        v5 = v3.length;
        v5 -= v1;
        if (v2 <= v5) goto L_005a;
        v5 = v1 + v2;
        v5 = new byte[v5];
        v6 = 0;
        java.lang.System.arraycopy(v3, v6, v5, v6, v1);
        v3 = v5;
        goto L_001a;
        v1 = exception;
        java.io.FileInputStream.close(v0);
        throw v1;
    }

    public void draw(android.graphics.Canvas p0) {
        v6 = this;
        v0 = v6.mBaseName; // java.io.File
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v0);
        v0 = result;
        if (v0 == null) goto L_008e;
        v0 = v6.mBackupName; // java.io.File
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v0);
        v0 = result;
        if (v0 != null) goto L_0084;
        v0 = v6.mBaseName; // java.io.File
        v1 = v6.mBackupName; // java.io.File
        // virtual: java.io.File.renameTo -> boolean
        result = java.io.File.renameTo(v0, v1);
        v0 = result;
        if (v0 != null) goto L_008e;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Couldn't rename file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v6.mBaseName; // java.io.File
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " to backup file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v6.mBackupName; // java.io.File
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "AtomicFile";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        goto L_008e;
        v0 = v6.mBaseName; // java.io.File
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        v0 = new java.io.FileOutputStream();
        v1 = v6.mBaseName; // java.io.File
        v0 = /* new java.io.FileOutputStream(v1); */ java.io.FileOutputStream.<init>(v0, v1);
        goto L_00c8;
        v0 = exception;
        v1 = v6.mBaseName; // java.io.File
        // virtual: java.io.File.getParentFile -> java.io.File
        result = java.io.File.getParentFile(v1);
        v1 = result;
        // virtual: java.io.File.mkdirs -> boolean
        result = java.io.File.mkdirs(v1);
        v2 = result;
        if (v2 == null) goto L_0100;
        v2 = new java.io.FileOutputStream();
        v3 = v6.mBaseName; // java.io.File
        v2 = /* new java.io.FileOutputStream(v3); */ java.io.FileOutputStream.<init>(v2, v3);
        v0 = v2;
        return v0;
        v2 = exception;
        v3 = new java.io.IOException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Couldn't create ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v6.mBaseName; // java.io.File
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.io.IOException(v4); */ java.io.IOException.<init>(v3, v4);
        throw v3;
        v2 = new java.io.IOException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Couldn't create directory ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = v6.mBaseName; // java.io.File
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.io.IOException(v3); */ java.io.IOException.<init>(v2, v3);
        throw v2;
    }

}
