package local.diagnostics;

// Decompiled from: Llocal/diagnostics/CrashReporter;
public final class CrashReporter {

    // --- Static Fields ---
    private static final java.lang.String FILE;
    private static final java.nio.charset.Charset UTF8;

    static {
        v0 = "UTF-8";
        // static: java.nio.charset.Charset.forName -> java.nio.charset.Charset
        result = java.nio.charset.Charset.forName(v0);
        v0 = result;
        local.diagnostics.CrashReporter.UTF8 = v0; // static java.nio.charset.Charset
        return;
    }

    public void CrashReporter() {
        super();
        return;
    }

    static java.lang.String access$000() {
        // static: local.diagnostics.CrashReporter.header -> java.lang.String
        result = local.diagnostics.CrashReporter.header();
        v0 = result;
        return v0;
    }

    static void access$100(android.content.Context p0, java.lang.String p1) {
        local.diagnostics.CrashReporter.write(p0, p1);
        return;
    }

    public static void clear(android.content.Context p0) {
        v0 = "hihi_v3_last_crash.txt";
        // virtual: android.content.Context.deleteFile -> boolean
        result = android.content.Context.deleteFile(p0, v0);
        v0 = "hihi_crash_diag";
        v1 = 0;
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(p0, v0, v1);
        p0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(p0);
        p0 = result;
        v0 = "exit_seen";
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v1 = result;
        // interface: android.content.SharedPreferences$Editor.putLong -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putLong(p0, v0, v1, v2);
        p0 = result;
        // interface: android.content.SharedPreferences$Editor.commit -> boolean
        result = android.content.SharedPreferences$Editor.commit(p0);
        goto L_003e;
        p0 = exception;
        return;
    }

    private static void collectPreviousExit(android.content.Context p0) {
        v0 = "exit_seen";
        v1 = "hihi_crash_diag";
        v2 = "\n";
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 30;
        if (v3 >= v4) goto L_001a;
        return;
        v3 = "activity";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(p0, v3);
        v3 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v4 = result;
        v5 = "getHistoricalProcessExitReasons";
        v6 = 3;
        v7 = new java.lang.Class[v6];
        v8 = java.lang.String.class;
        v9 = 0;
        v0[v7] = v8;
        v8 = java.lang.Integer.TYPE; // static java.lang.Class
        v10 = 1;
        v0[v7] = v8;
        v8 = java.lang.Integer.TYPE; // static java.lang.Class
        v11 = 2;
        v0[v7] = v8;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v4, v5, v7);
        v4 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v5 = result;
        v7 = 10;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v7 = result;
        v6 = new java.lang.Object[v6];
        v8 = 0;
        v0[v6] = v8;
        v0[v6] = v5;
        v0[v6] = v7;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v4, v3, v6);
        v3 = result;
        v3 = (java.util.List) v0;
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(p0, v1, v9);
        v4 = result;
        v5 = 0L;
        // interface: android.content.SharedPreferences.getLong -> long
        result = android.content.SharedPreferences.getLong(v4, v0, v5, v6);
        v4 = result;
        if (v3 != null) goto L_00aa;
        return;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v3);
        v3 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v6 = result;
        if (v6 == null) goto L_029e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v6 = result;
        v7 = "getReason";
        // static: local.diagnostics.CrashReporter.get -> java.lang.Object
        result = local.diagnostics.CrashReporter.get(v6, v7);
        v7 = result;
        v7 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v7);
        v7 = result;
        v8 = "getTimestamp";
        // static: local.diagnostics.CrashReporter.get -> java.lang.Object
        result = local.diagnostics.CrashReporter.get(v6, v8);
        v8 = result;
        v8 = (java.lang.Long) v0;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v8);
        v11 = result;
        v8 = cmp-long(v11, v4);
        if (v8 <= 0) goto L_00b2;
        v8 = 2;
        if (v7 < v8) goto L_00b2;
        v8 = 3;
        if (v7 == v8) goto L_00b2;
        v8 = 7;
        if (v7 <= v8) goto L_0112;
        goto L_00b2;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // static: local.diagnostics.CrashReporter.header -> java.lang.String
        result = local.diagnostics.CrashReporter.header();
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = "\nSYSTEM EXIT\nTime: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = new java.util.Date();
        v4 = /* new java.util.Date(v11, v12); */ java.util.Date.<init>(v4, v11, v12);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = "\nReason: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v7);
        v3 = result;
        v4 = " (1=self exit, 2=signal, 3=low memory, 4=Java crash, 5=native crash, 6=ANR, 7=startup failure)\nStatus: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = "getStatus";
        // static: local.diagnostics.CrashReporter.get -> java.lang.Object
        result = local.diagnostics.CrashReporter.get(v6, v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = "\nDescription: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = "getDescription";
        // static: local.diagnostics.CrashReporter.get -> java.lang.Object
        result = local.diagnostics.CrashReporter.get(v6, v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v3 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "getTraceInputStream";
        // static: local.diagnostics.CrashReporter.get -> java.lang.Object
        result = local.diagnostics.CrashReporter.get(v6, v4);
        v4 = result;
        v4 = (java.io.InputStream) v0;
        if (v4 == null) goto L_022a;
        v5 = 7.346839692639297e-40f; // 0x00080000
        // static: local.diagnostics.CrashReporter.readLimited -> byte[]
        result = local.diagnostics.CrashReporter.readLimited(v4, v5);
        v5 = result;
        java.io.InputStream.close(v4);
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v3);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        v4 = result;
        v6 = 5;
        if (v7 != v6) goto L_01fe;
        // static: local.diagnostics.TombstoneReader.render -> java.lang.String
        result = local.diagnostics.TombstoneReader.render(v5);
        v5 = result;
        goto L_020e;
        v6 = new java.lang.String();
        v7 = local.diagnostics.CrashReporter.UTF8; // static java.nio.charset.Charset
        v6 = /* new java.lang.String(v5, v7); */ java.lang.String.<init>(v6, v5, v7);
        v5 = v6;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v3 = result;
        goto L_022a;
        v5 = exception;
        java.io.InputStream.close(v4);
        throw v5;
        goto L_0276;
        v4 = exception;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        v3 = result;
        v5 = "\nSystem trace unavailable: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        v3 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v4 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v3 = result;
        goto L_022a;
        local.diagnostics.CrashReporter.write(p0, v3);
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(p0, v1, v9);
        p0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(p0);
        p0 = result;
        // interface: android.content.SharedPreferences$Editor.putLong -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putLong(p0, v0, v11, v12);
        p0 = result;
        android.content.SharedPreferences$Editor.apply(p0);
        return;
        p0 = exception;
        return;
    }

    private static void discardRoutineExit(android.content.Context p0) {
        // static: local.diagnostics.CrashReporter.read -> java.lang.String
        result = local.diagnostics.CrashReporter.read(p0);
        v0 = result;
        v1 = "\nSYSTEM EXIT\n";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0042;
        v1 = "\nReason: 3 ";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v0, v1);
        v1 = result;
        if (v1 != null) goto L_0038;
        v1 = "\nReason: 1 ";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0042;
        v0 = "hihi_v3_last_crash.txt";
        // virtual: android.content.Context.deleteFile -> boolean
        result = android.content.Context.deleteFile(p0, v0);
        return;
    }

    private static java.lang.Object get(java.lang.Object p0, java.lang.String p1) {
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(p0);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v0, p1, v2);
        p1 = result;
        v0 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(p1, p0, v0);
        p0 = result;
        return p0;
    }

    private static java.lang.String header() {
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "HIHI V3 DIAGNOSTIC v3\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = new java.util.Date();
        v1 = /* new java.util.Date(); */ java.util.Date.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = "\nSDK ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = "; model ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = android.os.Build.MODEL; // static java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = "; ABI ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = android.os.Build.CPU_ABI; // static java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        v1 = "\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v0 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    public static void install(android.content.Context p0) {
        // static: java.lang.Thread.getDefaultUncaughtExceptionHandler -> java.lang.Thread$UncaughtExceptionHandler
        result = java.lang.Thread.getDefaultUncaughtExceptionHandler();
        v0 = result;
        v1 = (v0 instanceof local.diagnostics.CrashReporter$Recorder) ? 1 : 0;
        if (v1 != null) goto L_002c;
        v1 = new local.diagnostics.CrashReporter$Recorder();
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(p0);
        p0 = result;
        v1 = /* new local.diagnostics.CrashReporter$Recorder(p0, v0); */ local.diagnostics.CrashReporter$Recorder.<init>(v1, p0, v0);
        java.lang.Thread.setDefaultUncaughtExceptionHandler(v1);
        goto L_002c;
        p0 = exception;
        return;
    }

    public static void migrateResourceFix(android.content.Context p0) {
        v0 = "hihi_vm_resource_fix_v2";
        v1 = 0;
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(p0, v0, v1);
        v0 = result;
        v1 = "installed";
        v2 = 0;
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v1, v2);
        v2 = result;
        if (v2 != null) goto L_003c;
        local.diagnostics.CrashReporter.clear(p0);
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v0 = result;
        v2 = 1;
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v0, v1, v2);
        android.content.SharedPreferences$Editor.apply(v0);
        return;
    }

    public static java.lang.String read(android.content.Context p0) {
        v0 = "hihi_v3_last_crash.txt";
        // virtual: android.content.Context.openFileInput -> java.io.FileInputStream
        result = android.content.Context.openFileInput(p0, v0);
        p0 = result;
        v0 = new java.lang.String();
        v1 = 400000;
        // static: local.diagnostics.CrashReporter.readLimited -> byte[]
        result = local.diagnostics.CrashReporter.readLimited(p0, v1);
        v1 = result;
        v2 = local.diagnostics.CrashReporter.UTF8; // static java.nio.charset.Charset
        v0 = /* new java.lang.String(v1, v2); */ java.lang.String.<init>(v0, v1, v2);
        java.io.InputStream.close(p0);
        return v0;
        v0 = exception;
        java.io.InputStream.close(p0);
        throw v0;
        p0 = exception;
        p0 = "Chưa có báo lỗi được";
        return p0;
    }

    private static byte[] readLimited(java.io.InputStream p0, int p1) {
        v0 = new java.io.ByteArrayOutputStream();
        v0 = /* new java.io.ByteArrayOutputStream(); */ java.io.ByteArrayOutputStream.<init>(v0);
        v1 = 8192;
        v2 = new byte[v1];
        v3 = 0;
        v4 = 0;
        if (v4 >= p1) goto L_003e;
        v5 = p1 - v4;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v5);
        v5 = result;
        // virtual: java.io.InputStream.read -> int
        result = java.io.InputStream.read(p0, v2, v3, v5);
        v5 = result;
        v6 = -1;
        if (v5 == v6) goto L_003e;
        java.io.ByteArrayOutputStream.write(v0, v2, v3, v5);
        v4 += v5;
        goto L_0016;
        // virtual: java.io.ByteArrayOutputStream.toByteArray -> byte[]
        result = java.io.ByteArrayOutputStream.toByteArray(v0);
        p0 = result;
        return p0;
    }

    public static boolean route(android.app.Activity p0) {
        v0 = 0;
        return v0;
    }

    public static void saveFailure(android.content.Context p0, java.lang.Throwable p1) {
        v0 = new java.io.StringWriter();
        v0 = /* new java.io.StringWriter(); */ java.io.StringWriter.<init>(v0);
        v1 = new java.io.PrintWriter();
        v1 = /* new java.io.PrintWriter(v0); */ java.io.PrintWriter.<init>(v1, v0);
        java.lang.Throwable.printStackTrace(p1, v1);
        p1 = new java.lang.StringBuilder();
        p1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(p1);
        // static: local.diagnostics.CrashReporter.header -> java.lang.String
        result = local.diagnostics.CrashReporter.header();
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(p1, v1);
        p1 = result;
        v1 = "\nSTARTUP ERROR\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(p1, v1);
        p1 = result;
        // virtual: java.io.StringWriter.toString -> java.lang.String
        result = java.io.StringWriter.toString(v0);
        v0 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(p1, v0);
        p1 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(p1);
        p1 = result;
        local.diagnostics.CrashReporter.write(p0, p1);
        goto L_0062;
        p0 = exception;
        return;
    }

    private static void write(android.content.Context p0, java.lang.String p1) {
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(p1);
        v0 = result;
        v1 = 0;
        v2 = 350000;
        if (v0 <= v2) goto L_0042;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(p1, v1, v2);
        p1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, p1);
        p1 = result;
        v0 = "\n[Report truncated]\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(p1, v0);
        p1 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(p1);
        p1 = result;
        v0 = "hihi_v3_last_crash.txt";
        // virtual: android.content.Context.openFileOutput -> java.io.FileOutputStream
        result = android.content.Context.openFileOutput(p0, v0, v1);
        p0 = result;
        v0 = local.diagnostics.CrashReporter.UTF8; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(p1, v0);
        p1 = result;
        java.io.FileOutputStream.write(p0, p1);
        java.io.FileOutputStream.close(p0);
        return;
        p1 = exception;
        java.io.FileOutputStream.close(p0);
        throw p1;
    }

}
