package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/SessionKeyStore;
public final class SessionKeyStore {

    // --- Static Fields ---
    private static java.lang.String FILE_NAME;

    static {
        v0 = ".karusa_session_key.dat";
        com.hihidev.dev.SessionKeyStore.FILE_NAME = v0; // static java.lang.String
        return;
    }

    private void SessionKeyStore() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static boolean isValid(java.lang.String p0) {
        v1 = p0;
        if (v1 == null) goto L_0022;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v1);
        v0 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private static java.lang.String loadFromPrivate(android.content.Context p0) {
        v4 = p0;
        v0 = 0;
        if (v4 != null) goto L_000c;
        return v0;
        v1 = new java.io.File();
        // virtual: android.content.Context.getFilesDir -> java.io.File
        result = android.content.Context.getFilesDir(v4);
        v2 = result;
        v3 = ".karusa_session_key.dat";
        v1 = /* new java.io.File(v2, v3); */ java.io.File.<init>(v1, v2, v3);
        // static: com.hihidev.dev.SessionKeyStore.readFile -> java.lang.String
        result = com.hihidev.dev.SessionKeyStore.readFile(v1);
        v0 = result;
        return v0;
        v1 = exception;
        return v0;
    }

    private static java.lang.String loadFromPublicDownload(android.content.Context p0) {
        v3 = p0;
        v0 = android.os.Environment.DIRECTORY_DOWNLOADS; // static java.lang.String
        // static: android.os.Environment.getExternalStoragePublicDirectory -> java.io.File
        result = android.os.Environment.getExternalStoragePublicDirectory(v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        v1 = new java.io.File();
        v2 = ".karusa_session_key.dat";
        v1 = /* new java.io.File(v0, v2); */ java.io.File.<init>(v1, v0, v2);
        // static: com.hihidev.dev.SessionKeyStore.readFile -> java.lang.String
        result = com.hihidev.dev.SessionKeyStore.readFile(v1);
        v2 = result;
        return v2;
        goto L_0034;
        v0 = exception;
        v0 = 0;
        return v0;
    }

    private static java.lang.String loadFromPublicMedia(android.content.Context p0) {
        v5 = p0;
        v0 = 0;
        if (v5 != null) goto L_000c;
        return v0;
        // virtual: android.content.Context.getExternalMediaDirs -> java.io.File[]
        result = android.content.Context.getExternalMediaDirs(v5);
        v1 = result;
        if (v1 == null) goto L_004a;
        v2 = v1.length;
        if (v2 <= 0) goto L_004a;
        v2 = 0;
        v3 = v0[v1];
        if (v3 == null) goto L_004a;
        v3 = new java.io.File();
        v2 = v0[v1];
        v4 = ".karusa_session_key.dat";
        v3 = /* new java.io.File(v2, v4); */ java.io.File.<init>(v3, v2, v4);
        v2 = v3;
        // static: com.hihidev.dev.SessionKeyStore.readFile -> java.lang.String
        result = com.hihidev.dev.SessionKeyStore.readFile(v2);
        v0 = result;
        return v0;
        v1 = exception;
        return v0;
    }

    public static java.lang.String loadSavedKey(android.content.Context p0) {
        v2 = p0;
        // static: com.hihidev.dev.SessionKeyStore.loadFromPrivate -> java.lang.String
        result = com.hihidev.dev.SessionKeyStore.loadFromPrivate(v2);
        v0 = result;
        // static: com.hihidev.dev.SessionKeyStore.isValid -> boolean
        result = com.hihidev.dev.SessionKeyStore.isValid(v0);
        v1 = result;
        if (v1 == null) goto L_001a;
        return v0;
        // static: com.hihidev.dev.SessionKeyStore.loadFromPublicMedia -> java.lang.String
        result = com.hihidev.dev.SessionKeyStore.loadFromPublicMedia(v2);
        v0 = result;
        // static: com.hihidev.dev.SessionKeyStore.isValid -> boolean
        result = com.hihidev.dev.SessionKeyStore.isValid(v0);
        v1 = result;
        if (v1 == null) goto L_0036;
        com.hihidev.dev.SessionKeyStore.saveToPrivate(v2, v0);
        return v0;
        // static: com.hihidev.dev.SessionKeyStore.loadFromPublicDownload -> java.lang.String
        result = com.hihidev.dev.SessionKeyStore.loadFromPublicDownload(v2);
        v0 = result;
        // static: com.hihidev.dev.SessionKeyStore.isValid -> boolean
        result = com.hihidev.dev.SessionKeyStore.isValid(v0);
        v1 = result;
        if (v1 == null) goto L_0052;
        com.hihidev.dev.SessionKeyStore.saveToPrivate(v2, v0);
        return v0;
        v1 = "";
        return v1;
    }

    private static java.lang.String readFile(java.io.File p0) {
        v7 = p0;
        v0 = 0;
        if (v7 == null) goto L_0074;
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v7);
        v1 = result;
        if (v1 == null) goto L_0074;
        // virtual: java.io.File.canRead -> boolean
        result = java.io.File.canRead(v7);
        v1 = result;
        if (v1 != null) goto L_0026;
        goto L_0074;
        v1 = new java.io.FileInputStream();
        v1 = /* new java.io.FileInputStream(v7); */ java.io.FileInputStream.<init>(v1, v7);
        // virtual: java.io.File.length -> long
        result = java.io.File.length(v7);
        v2 = result;
        v3 = (int) v2;
        v2 = new byte[v3];
        // virtual: java.io.FileInputStream.read -> int
        result = java.io.FileInputStream.read(v1, v2);
        v3 = result;
        java.io.FileInputStream.close(v1);
        if (v3 <= 0) goto L_006a;
        v4 = new java.lang.String();
        v5 = 0;
        v6 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        v4 = /* new java.lang.String(v2, v5, v3, v6); */ java.lang.String.<init>(v4, v2, v5, v3, v6);
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v4);
        v0 = result;
        return v0;
        goto L_0070;
        v1 = exception;
        return v0;
        return v0;
    }

    public static void saveKey(android.content.Context p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        if (v2 == null) goto L_0040;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v2);
        v0 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        goto L_0040;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v2);
        v0 = result;
        com.hihidev.dev.SessionKeyStore.saveToPrivate(v1, v0);
        com.hihidev.dev.SessionKeyStore.saveToPublicMedia(v1, v0);
        com.hihidev.dev.SessionKeyStore.saveToPublicDownload(v1, v0);
        return;
        return;
    }

    private static void saveToPrivate(android.content.Context p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return;
        v0 = new java.io.File();
        // virtual: android.content.Context.getFilesDir -> java.io.File
        result = android.content.Context.getFilesDir(v3);
        v1 = result;
        v2 = ".karusa_session_key.dat";
        v0 = /* new java.io.File(v1, v2); */ java.io.File.<init>(v0, v1, v2);
        com.hihidev.dev.SessionKeyStore.writeFile(v0, v4);
        goto L_0032;
        v0 = exception;
        return;
    }

    private static void saveToPublicDownload(android.content.Context p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Environment.DIRECTORY_DOWNLOADS; // static java.lang.String
        // static: android.os.Environment.getExternalStoragePublicDirectory -> java.io.File
        result = android.os.Environment.getExternalStoragePublicDirectory(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v0);
        v1 = result;
        if (v1 != null) goto L_002a;
        // virtual: java.io.File.mkdirs -> boolean
        result = java.io.File.mkdirs(v0);
        v1 = new java.io.File();
        v2 = ".karusa_session_key.dat";
        v1 = /* new java.io.File(v0, v2); */ java.io.File.<init>(v1, v0, v2);
        com.hihidev.dev.SessionKeyStore.writeFile(v1, v4);
        goto L_0046;
        v0 = exception;
        return;
    }

    private static void saveToPublicMedia(android.content.Context p0, java.lang.String p1) {
        v4 = p0;
        v5 = p1;
        if (v4 != null) goto L_000e;
        return;
        // virtual: android.content.Context.getExternalMediaDirs -> java.io.File[]
        result = android.content.Context.getExternalMediaDirs(v4);
        v0 = result;
        if (v0 == null) goto L_005c;
        v1 = v0.length;
        if (v1 <= 0) goto L_005c;
        v1 = 0;
        v2 = v0[v0];
        if (v2 == null) goto L_005c;
        v1 = v0[v0];
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v1);
        v2 = result;
        if (v2 != null) goto L_0040;
        // virtual: java.io.File.mkdirs -> boolean
        result = java.io.File.mkdirs(v1);
        v2 = new java.io.File();
        v3 = ".karusa_session_key.dat";
        v2 = /* new java.io.File(v1, v3); */ java.io.File.<init>(v2, v1, v3);
        com.hihidev.dev.SessionKeyStore.writeFile(v2, v5);
        goto L_005c;
        v0 = exception;
        return;
    }

    private static void writeFile(java.io.File p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        v0 = new java.io.FileOutputStream();
        v0 = /* new java.io.FileOutputStream(v2); */ java.io.FileOutputStream.<init>(v0, v2);
        v1 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v3, v1);
        v1 = result;
        java.io.FileOutputStream.write(v0, v1);
        java.io.FileOutputStream.flush(v0);
        java.io.FileOutputStream.close(v0);
        goto L_0036;
        v0 = exception;
        return;
    }

}
