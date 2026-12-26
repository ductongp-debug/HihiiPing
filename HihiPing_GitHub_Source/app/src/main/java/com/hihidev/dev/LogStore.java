package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/LogStore;
public final class LogStore {

    // --- Static Fields ---
    private static java.lang.String FILE;
    private static final long MAX_BYTES;
    private static final com.hihidev.dev.LogStore NOOP;
    private static volatile com.hihidev.dev.LogStore instance;

    // --- Instance Fields ---
    private final java.io.File file;
    private final java.lang.ThreadLocal fmt;
    private final java.lang.Object lock;

    static {
        v0 = "velqerix_log.txt";
        com.hihidev.dev.LogStore.FILE = v0; // static java.lang.String
        v0 = new com.hihidev.dev.LogStore();
        v1 = 0;
        v0 = /* new com.hihidev.dev.LogStore(v1); */ com.hihidev.dev.LogStore.<init>(v0, v1);
        com.hihidev.dev.LogStore.NOOP = v0; // static com.hihidev.dev.LogStore
        return;
    }

    private void LogStore(java.io.File p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new com.hihidev.dev.LogStore$1();
        v0 = /* new com.hihidev.dev.LogStore$1(v1); */ com.hihidev.dev.LogStore$1.<init>(v0, v1);
        v1.fmt = v0; // java.lang.ThreadLocal
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v1.lock = v0; // java.lang.Object
        v1.file = v2; // java.io.File
        return;
    }

    public static com.hihidev.dev.LogStore get() {
        v0 = com.hihidev.dev.LogStore.instance; // static com.hihidev.dev.LogStore
        if (v0 == null) goto L_000e;
        v1 = v0;
        goto L_0012;
        v1 = com.hihidev.dev.LogStore.NOOP; // static com.hihidev.dev.LogStore
        return v1;
    }

    public static com.hihidev.dev.LogStore init(android.content.Context p0) {
        v6 = p0;
        v0 = com.hihidev.dev.LogStore.instance; // static com.hihidev.dev.LogStore
        if (v0 != null) goto L_0072;
        v0 = com.hihidev.dev.LogStore.class;
        synchronized (v0) {
        v1 = com.hihidev.dev.LogStore.instance; // static com.hihidev.dev.LogStore
        if (v1 != null) goto L_0066;
        v1 = com.hihidev.dev.LogStore.NOOP; // static com.hihidev.dev.LogStore
        v2 = new com.hihidev.dev.LogStore();
        v3 = new java.io.File();
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v6);
        v4 = result;
        // virtual: android.content.Context.getFilesDir -> java.io.File
        result = android.content.Context.getFilesDir(v4);
        v4 = result;
        v5 = "velqerix_log.txt";
        v3 = /* new java.io.File(v4, v5); */ java.io.File.<init>(v3, v4, v5);
        v2 = /* new com.hihidev.dev.LogStore(v3); */ com.hihidev.dev.LogStore.<init>(v2, v3);
        v1 = v2;
        goto L_0062;
        v2 = exception;
        v3 = "LogStore";
        v4 = "init falló, log en memori";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v4, v2);
        com.hihidev.dev.LogStore.instance = v1; // static com.hihidev.dev.LogStore
        } // end synchronized v0
        goto L_0072;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = com.hihidev.dev.LogStore.instance; // static com.hihidev.dev.LogStore
        return v0;
    }

    private byte[] readRaw() {
        v7 = this;
        v0 = v7.file; // java.io.File
        if (v0 == null) goto L_006e;
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v0);
        v1 = result;
        if (v1 == null) goto L_006e;
        v1 = new java.io.FileInputStream();
        v2 = v7.file; // java.io.File
        v1 = /* new java.io.FileInputStream(v2); */ java.io.FileInputStream.<init>(v1, v2);
        v2 = v7.file; // java.io.File
        // virtual: java.io.File.length -> long
        result = java.io.File.length(v2);
        v2 = result;
        v3 = (int) v2;
        v2 = new byte[v3];
        v4 = 0;
        if (v4 >= v3) goto L_005a;
        v5 = v3 - v4;
        // virtual: java.io.FileInputStream.read -> int
        result = java.io.FileInputStream.read(v1, v2, v4, v5);
        v5 = result;
        v6 = -1;
        if (v5 != v6) goto L_0054;
        goto L_005a;
        v4 += v5;
        goto L_003a;
        java.io.FileInputStream.close(v1);
        return v2;
        v2 = exception;
        java.io.FileInputStream.close(v1);
        throw v2;
        goto L_0074;
        v0 = exception;
        v0 = 0;
        return v0;
    }

    private void trim() {
        v6 = this;
        // direct: com.hihidev.dev.LogStore.readRaw -> byte[]
        result = com.hihidev.dev.LogStore.readRaw(v6);
        v0 = result;
        if (v0 == null) goto L_0060;
        v1 = v0.length;
        v1 = (long) v1;
        v3 = 204800L;
        v5 = cmp-long(v1, v3);
        if (v5 <= 0) goto L_0060;
        v1 = 204800;
        v2 = new byte[v1];
        v3 = v0.length;
        v3 -= v1;
        v4 = 0;
        java.lang.System.arraycopy(v0, v3, v2, v4, v1);
        v1 = new java.io.FileOutputStream();
        v3 = v6.file; // java.io.File
        v1 = /* new java.io.FileOutputStream(v3, v4); */ java.io.FileOutputStream.<init>(v1, v3, v4);
        java.io.FileOutputStream.write(v1, v2);
        java.io.FileOutputStream.close(v1);
        goto L_0060;
        v3 = exception;
        java.io.FileOutputStream.close(v1);
        throw v3;
        goto L_0066;
        v0 = exception;
        return;
    }

    private void write(java.lang.String p0, java.lang.String p1, java.lang.String p2, java.lang.Throwable p3) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v14 = p2;
        v15 = p3;
        v0 = v11.file; // java.io.File
        if (v0 != null) goto L_0040;
        if (v15 == null) goto L_0030;
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v14);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v13, v0, v15);
        return;
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v14);
        v0 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v13, v0);
        return;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = v11.fmt; // java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v1);
        v1 = result;
        v1 = (java.text.SimpleDateFormat) v0;
        v2 = new java.util.Date();
        v2 = /* new java.util.Date(); */ java.util.Date.<init>(v2);
        // virtual: java.text.SimpleDateFormat.format -> java.lang.String
        result = java.text.SimpleDateFormat.format(v1, v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 32;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v12);
        v1 = 47;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v13);
        v1 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        if (v14 != null) goto L_00aa;
        v1 = "null";
        v14 = v1;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v14);
        v1 = 10;
        if (v15 == null) goto L_00e6;
        v2 = new java.io.StringWriter();
        v2 = /* new java.io.StringWriter(); */ java.io.StringWriter.<init>(v2);
        v3 = new java.io.PrintWriter();
        v3 = /* new java.io.PrintWriter(v2); */ java.io.PrintWriter.<init>(v3, v2);
        java.lang.Throwable.printStackTrace(v15, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.io.StringWriter.toString -> java.lang.String
        result = java.io.StringWriter.toString(v2);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v11.lock; // java.lang.Object
        synchronized (v1) {
        v2 = v11.file; // java.io.File
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v2);
        v2 = result;
        v3 = new java.io.FileOutputStream();
        v4 = v11.file; // java.io.File
        v5 = 1;
        v3 = /* new java.io.FileOutputStream(v4, v5); */ java.io.FileOutputStream.<init>(v3, v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v4 = result;
        v6 = "UTF-8";
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v4, v6);
        v4 = result;
        if (v2 == null) goto L_0164;
        v6 = v11.file; // java.io.File
        // virtual: java.io.File.length -> long
        result = java.io.File.length(v6);
        v6 = result;
        v8 = v4.length;
        v8 = (long) v8;
        v6 += v8;
        v8 = 204800L;
        v10 = cmp-long(v6, v8);
        if (v10 <= 0) goto L_0164;
        java.io.FileOutputStream.close(v3);
        com.hihidev.dev.LogStore.trim(v11);
        v6 = new java.io.FileOutputStream();
        v7 = v11.file; // java.io.File
        v6 = /* new java.io.FileOutputStream(v7, v5); */ java.io.FileOutputStream.<init>(v6, v7, v5);
        v3 = v6;
        java.io.FileOutputStream.write(v3, v4);
        java.io.FileOutputStream.close(v3);
        } // end synchronized v1
        goto L_018c;
        v4 = exception;
        java.io.FileOutputStream.close(v3);
        throw v4;
        v2 = exception;
        } // end synchronized v1
        throw v2;
        v0 = exception;
        return;
    }

    public void method_44119() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = "E";
        com.hihidev.dev.LogStore.write(v1, v0, v2, v3, v4);
        return;
    }

    public void method_44121() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = "I";
        v1 = 0;
        com.hihidev.dev.LogStore.write(v2, v0, v3, v4, v1);
        return;
    }

    public void method_44123() {
        v4 = this;
        v0 = v4.lock; // java.lang.Object
        synchronized (v0) {
        // direct: com.hihidev.dev.LogStore.readRaw -> byte[]
        result = com.hihidev.dev.LogStore.readRaw(v4);
        v1 = result;
        if (v1 != null) goto L_0020;
        v2 = "(sin logs todavía — inicia la app y reintenta el emparejamien";
        } // end synchronized v0
        return v2;
        v2 = new java.lang.String();
        v3 = "UTF-8";
        v2 = /* new java.lang.String(v1, v3); */ java.lang.String.<init>(v2, v1, v3);
        } // end synchronized v0
        return v2;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "(no se pudo leer el log: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v0);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        return v1;
    }

}
