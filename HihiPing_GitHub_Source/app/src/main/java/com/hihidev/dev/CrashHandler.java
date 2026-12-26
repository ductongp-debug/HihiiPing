package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/CrashHandler;
public class CrashHandler implements java.lang.Thread$UncaughtExceptionHandler {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static volatile com.hihidev.dev.CrashHandler sInstance;

    // --- Instance Fields ---
    private final android.content.Context mContext;
    private final java.lang.Thread$UncaughtExceptionHandler mDefaultHandler;

    static {
        v0 = "CrashHandler";
        com.hihidev.dev.CrashHandler.TAG = v0; // static java.lang.String
        return;
    }

    private void CrashHandler(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v2);
        v0 = result;
        v1.mContext = v0; // android.content.Context
        // static: java.lang.Thread.getDefaultUncaughtExceptionHandler -> java.lang.Thread$UncaughtExceptionHandler
        result = java.lang.Thread.getDefaultUncaughtExceptionHandler();
        v0 = result;
        v1.mDefaultHandler = v0; // java.lang.Thread$UncaughtExceptionHandler
        return;
    }

    public static com.hihidev.dev.CrashHandler getInstance() {
        v0 = com.hihidev.dev.CrashHandler.sInstance; // static com.hihidev.dev.CrashHandler
        return v0;
    }

    public static java.lang.String getRecentLogcat(int p0) {
        v0 = 66;
        result = noxid.fox.sckit.VMPPBridge.s_I_L(v0, p0); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    public static void init(android.content.Context p0) {
        v3 = p0;
        v0 = com.hihidev.dev.CrashHandler.class;
        synchronized (v0) {
        v1 = com.hihidev.dev.CrashHandler.sInstance; // static com.hihidev.dev.CrashHandler
        if (v1 != null) goto L_003c;
        v1 = new com.hihidev.dev.CrashHandler();
        v1 = /* new com.hihidev.dev.CrashHandler(v3); */ com.hihidev.dev.CrashHandler.<init>(v1, v3);
        com.hihidev.dev.CrashHandler.sInstance = v1; // static com.hihidev.dev.CrashHandler
        v1 = com.hihidev.dev.CrashHandler.sInstance; // static com.hihidev.dev.CrashHandler
        java.lang.Thread.setDefaultUncaughtExceptionHandler(v1);
        v1 = "CrashHandler";
        v2 = "CrashHandler initialized successfully.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        } // end synchronized v0
        return;
        v3 = exception;
        } // end synchronized v0
        throw v3;
    }

    private void saveCrashLogToFile(java.lang.String p0) {
        v9 = this;
        v10 = p0;
        v0 = "Crash log written to: ";
        v1 = "crash_log.txt";
        v2 = "CrashHandler";
        v3 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v10, v3);
        v3 = result;
        v4 = v9.mContext; // android.content.Context
        v5 = 0;
        // virtual: android.content.Context.getExternalFilesDir -> java.io.File
        result = android.content.Context.getExternalFilesDir(v4, v5);
        v4 = result;
        if (v4 == null) goto L_00a2;
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v4);
        v5 = result;
        if (v5 != null) goto L_0050;
        // virtual: java.io.File.mkdirs -> boolean
        result = java.io.File.mkdirs(v4);
        v5 = result;
        if (v5 == null) goto L_00a2;
        v5 = new java.io.File();
        v5 = /* new java.io.File(v4, v1); */ java.io.File.<init>(v5, v4, v1);
        v6 = new java.io.FileOutputStream();
        v6 = /* new java.io.FileOutputStream(v5); */ java.io.FileOutputStream.<init>(v6, v5);
        java.io.FileOutputStream.write(v6, v3);
        java.io.FileOutputStream.flush(v6);
        java.io.FileOutputStream.close(v6);
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v0);
        // virtual: java.io.File.getAbsolutePath -> java.lang.String
        result = java.io.File.getAbsolutePath(v5);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v7 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v7);
        goto L_00da;
        v4 = exception;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Failed writing to ext files dir: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.Throwable.getMessage -> java.lang.String
        result = java.lang.Throwable.getMessage(v4);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v5);
        v4 = new java.io.File();
        v5 = v9.mContext; // android.content.Context
        // virtual: android.content.Context.getFilesDir -> java.io.File
        result = android.content.Context.getFilesDir(v5);
        v5 = result;
        v4 = /* new java.io.File(v5, v1); */ java.io.File.<init>(v4, v5, v1);
        v5 = new java.io.FileOutputStream();
        v5 = /* new java.io.FileOutputStream(v4); */ java.io.FileOutputStream.<init>(v5, v4);
        java.io.FileOutputStream.write(v5, v3);
        java.io.FileOutputStream.flush(v5);
        java.io.FileOutputStream.close(v5);
        goto L_0112;
        v4 = exception;
        v4 = android.os.Environment.DIRECTORY_DOWNLOADS; // static java.lang.String
        // static: android.os.Environment.getExternalStoragePublicDirectory -> java.io.File
        result = android.os.Environment.getExternalStoragePublicDirectory(v4);
        v4 = result;
        if (v4 == null) goto L_0196;
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v4);
        v5 = result;
        if (v5 != null) goto L_013c;
        // virtual: java.io.File.mkdirs -> boolean
        result = java.io.File.mkdirs(v4);
        v5 = result;
        if (v5 == null) goto L_0196;
        v5 = new java.io.File();
        v5 = /* new java.io.File(v4, v1); */ java.io.File.<init>(v5, v4, v1);
        v1 = v5;
        v5 = new java.io.FileOutputStream();
        v5 = /* new java.io.FileOutputStream(v1); */ java.io.FileOutputStream.<init>(v5, v1);
        java.io.FileOutputStream.write(v5, v3);
        java.io.FileOutputStream.flush(v5);
        java.io.FileOutputStream.close(v5);
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v0);
        // virtual: java.io.File.getAbsolutePath -> java.lang.String
        result = java.io.File.getAbsolutePath(v1);
        v0 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v0 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v0);
        goto L_0196;
        v0 = exception;
        v0 = new java.io.File();
        v1 = "/storage/emulated/0/no root/crash.txt";
        v0 = /* new java.io.File(v1); */ java.io.File.<init>(v0, v1);
        v1 = new java.io.FileOutputStream();
        v1 = /* new java.io.FileOutputStream(v0); */ java.io.FileOutputStream.<init>(v1, v0);
        java.io.FileOutputStream.write(v1, v3);
        java.io.FileOutputStream.flush(v1);
        java.io.FileOutputStream.close(v1);
        goto L_01ca;
        v0 = exception;
        return;
    }

    private boolean startCrashActivity(java.lang.String p0, java.lang.Throwable p1) {
        v0 = 75;
        result = noxid.fox.sckit.VMPPBridge.i_LL_Z(v0, this, p0, p1); // boolean
        v0 = result;
        return v0;
    }

    public void method_43347() {
        v0 = 81;
        result = noxid.fox.sckit.VMPPBridge.i_LL_L(v0, this, v2, v3); // java.lang.Object
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    public void method_43353() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = "CrashHandler";
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "FATAL CRASH in thread: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        if (v6 == null) goto L_0038;
        // virtual: java.lang.Thread.getName -> java.lang.String
        result = java.lang.Thread.getName(v6);
        v2 = result;
        goto L_003e;
        v2 = "unknown";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v1, v7);
        // virtual: com.hihidev.dev.CrashHandler.generateCrashReport -> java.lang.String
        result = com.hihidev.dev.CrashHandler.generateCrashReport(v5, v6, v7);
        v1 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v1);
        com.hihidev.dev.CrashHandler.saveCrashLogToFile(v5, v1);
        // direct: com.hihidev.dev.CrashHandler.startCrashActivity -> boolean
        result = com.hihidev.dev.CrashHandler.startCrashActivity(v5, v1, v7);
        v2 = result;
        if (v2 != null) goto L_0092;
        v3 = v5.mDefaultHandler; // java.lang.Thread$UncaughtExceptionHandler
        if (v3 == null) goto L_0092;
        v3 = "Fallback to default uncaught exception handler.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v3);
        v3 = v5.mDefaultHandler; // java.lang.Thread$UncaughtExceptionHandler
        java.lang.Thread$UncaughtExceptionHandler.uncaughtException(v3, v6, v7);
        return;
        v3 = 1000L;
        java.lang.Thread.sleep(v3, v4);
        goto L_00a2;
        v3 = exception;
        // static: android.os.Process.myPid -> int
        result = android.os.Process.myPid();
        v3 = result;
        android.os.Process.killProcess(v3);
        v3 = 10;
        java.lang.System.exit(v3);
        goto L_0100;
        v1 = exception;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Error inside CrashHandler: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.Throwable.getMessage -> java.lang.String
        result = java.lang.Throwable.getMessage(v1);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v2, v1);
        v0 = v5.mDefaultHandler; // java.lang.Thread$UncaughtExceptionHandler
        if (v0 == null) goto L_0100;
        java.lang.Thread$UncaughtExceptionHandler.uncaughtException(v0, v6, v7);
        return;
    }

}
