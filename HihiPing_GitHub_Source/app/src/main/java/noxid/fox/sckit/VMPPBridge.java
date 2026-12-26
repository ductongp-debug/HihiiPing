package noxid.fox.sckit;

// Decompiled from: Lnoxid/fox/sckit/VMPPBridge;
public final class VMPPBridge {

    // --- Static Fields ---
    private static final java.lang.String TAG;
    private static java.lang.String libraryName;
    private static boolean loaded;
    private static java.lang.String packageName;

    static {
        v0 = "com.hihidev.dev";
        v2 = v0;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v2); // java.lang.String
        v0 = result;
        noxid.fox.sckit.VMPPBridge.packageName = v0; // static java.lang.String
        v0 = "HjkNative";
        v2 = v0;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v2); // java.lang.String
        v0 = result;
        noxid.fox.sckit.VMPPBridge.libraryName = v0; // static java.lang.String
        v0 = 0;
        noxid.fox.sckit.VMPPBridge.loaded = v0; // static boolean
        noxid.fox.sckit.VMPPBridge.loadLibrary();
        return;
    }

    public void VMPPBridge() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static java.lang.String decrypt(java.lang.String p0) {
        return p0;
    }

    public static native native java.lang.String decrypt(byte[] p0);

    public static native native java.lang.String decryptString(int p0);

    private static void extractFile(java.util.zip.ZipFile p0, java.lang.String p1, java.io.FileDescriptor p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // virtual: java.util.zip.ZipFile.getEntry -> java.util.zip.ZipEntry
        result = java.util.zip.ZipFile.getEntry(v7, v8);
        v0 = result;
        if (v0 == null) goto L_00a4;
        // virtual: java.util.zip.ZipFile.getInputStream -> java.io.InputStream
        result = java.util.zip.ZipFile.getInputStream(v7, v0);
        v1 = result;
        v2 = new java.io.FileOutputStream();
        v2 = /* new java.io.FileOutputStream(v9); */ java.io.FileOutputStream.<init>(v2, v9);
        v3 = 9.183549615799121e-41f; // 0x00010000
        v3 = new byte[v3];
        // virtual: java.io.InputStream.read -> int
        result = java.io.InputStream.read(v1, v3);
        v4 = result;
        v5 = v4;
        v6 = -1;
        if (v4 == v6) goto L_004e;
        v4 = 0;
        java.io.FileOutputStream.write(v2, v3, v4, v5);
        goto L_0032;
        java.io.FileOutputStream.flush(v2);
        // virtual: java.io.FileOutputStream.getFD -> java.io.FileDescriptor
        result = java.io.FileOutputStream.getFD(v2);
        v4 = result;
        java.io.FileDescriptor.sync(v4);
        java.io.FileOutputStream.close(v2);
        if (v1 == null) goto L_0072;
        java.io.InputStream.close(v1);
        return;
        v3 = exception;
        java.io.FileOutputStream.close(v2);
        goto L_0088;
        v4 = exception;
        noxid.fox.sckit.demo.VMPPBridge$$ExternalSyntheticBackport0.m(v3, v4);
        throw v3;
        v2 = exception;
        if (v1 == null) goto L_00a2;
        java.io.InputStream.close(v1);
        goto L_00a2;
        v3 = exception;
        noxid.fox.sckit.demo.VMPPBridge$$ExternalSyntheticBackport0.m(v2, v3);
        throw v2;
        v1 = new java.io.FileNotFoundException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Cannot find ";
        v12 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v12); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        v2 = result;
        v3 = " in ";
        v12 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v12); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v2 = result;
        // virtual: java.util.zip.ZipFile.getName -> java.lang.String
        result = java.util.zip.ZipFile.getName(v7);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.io.FileNotFoundException(v2); */ java.io.FileNotFoundException.<init>(v1, v2);
        goto L_010e;
        throw v1;
        goto L_010c;
    }

    public static java.lang.String getApkPath(java.lang.String p0) {
        v4 = p0;
        // static: noxid.fox.sckit.VMPPBridge.getApkPaths -> java.util.List
        result = noxid.fox.sckit.VMPPBridge.getApkPaths(v4);
        v0 = result;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_006a;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_005a;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.lang.String) v0;
        v3 = "/base.apk";
        v7 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v7); // java.lang.String
        v3 = result;
        // virtual: java.lang.String.endsWith -> boolean
        result = java.lang.String.endsWith(v2, v3);
        v3 = result;
        if (v3 == null) goto L_0056;
        return v2;
        goto L_0020;
        v1 = 0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v1);
        v1 = result;
        v1 = (java.lang.String) v0;
        return v1;
        v1 = new java.io.IOException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Package not found or pm path returned no result: ";
        v7 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v7); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v2 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.io.IOException(v2); */ java.io.IOException.<init>(v1, v2);
        goto L_00ac;
        throw v1;
        goto L_00aa;
    }

    public static java.util.List getApkPaths(java.lang.String p0) {
        v8 = p0;
        v0 = "package:";
        v11 = v0;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v11); // java.lang.String
        v0 = result;
        if (v8 == null) goto L_01a8;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v8);
        v1 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_01a8;
        v1 = new java.lang.ProcessBuilder();
        v2 = 3;
        v2 = new java.lang.String[v2];
        v3 = "/system/bin/pm";
        v11 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v11); // java.lang.String
        v3 = result;
        v4 = 0;
        v0[v2] = v3;
        v3 = "path";
        v11 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v11); // java.lang.String
        v3 = result;
        v4 = 1;
        v0[v2] = v3;
        v3 = 2;
        v0[v2] = v8;
        v1 = /* new java.lang.ProcessBuilder(v2); */ java.lang.ProcessBuilder.<init>(v1, v2);
        // virtual: java.lang.ProcessBuilder.redirectErrorStream -> java.lang.ProcessBuilder
        result = java.lang.ProcessBuilder.redirectErrorStream(v1, v4);
        v1 = result;
        // virtual: java.lang.ProcessBuilder.start -> java.lang.Process
        result = java.lang.ProcessBuilder.start(v1);
        v1 = result;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = new java.io.BufferedReader();
        v5 = new java.io.InputStreamReader();
        // virtual: java.lang.Process.getInputStream -> java.io.InputStream
        result = java.lang.Process.getInputStream(v1);
        v6 = result;
        v5 = /* new java.io.InputStreamReader(v6); */ java.io.InputStreamReader.<init>(v5, v6);
        v4 = /* new java.io.BufferedReader(v5); */ java.io.BufferedReader.<init>(v4, v5);
        // virtual: java.io.BufferedReader.readLine -> java.lang.String
        result = java.io.BufferedReader.readLine(v4);
        v5 = result;
        v6 = v5;
        if (v5 == null) goto L_0110;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v6);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        v6 = result;
        v7 = 10;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v5, v0);
        v6 = result;
        if (v6 == null) goto L_00ae;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v0);
        v6 = result;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v5, v6);
        v6 = result;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v6);
        v6 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v6);
        v7 = result;
        if (v7 != null) goto L_010c;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v6);
        goto L_00ae;
        java.io.BufferedReader.close(v4);
        // virtual: java.lang.Process.waitFor -> int
        result = java.lang.Process.waitFor(v1);
        v0 = result;
        if (v0 != null) goto L_0124;
        return v2;
        v4 = new java.io.IOException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "pm path failed, exitCode=";
        v11 = v6;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v11); // java.lang.String
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v0);
        v5 = result;
        v6 = ", output=";
        v11 = v6;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v11); // java.lang.String
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v5 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v6 = result;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v6);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v5 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new java.io.IOException(v5); */ java.io.IOException.<init>(v4, v5);
        throw v4;
        v0 = exception;
        java.io.BufferedReader.close(v4);
        goto L_01a6;
        v5 = exception;
        noxid.fox.sckit.demo.VMPPBridge$$ExternalSyntheticBackport0.m(v0, v5);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "packageName is empty";
        v11 = v1;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v11); // java.lang.String
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        goto L_01c8;
        throw v0;
        goto L_01c6;
    }

    private static android.content.pm.ApplicationInfo getApplicationInfo(java.lang.String p0) {
        v5 = p0;
        v0 = "package";
        v8 = v0;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v0 = result;
        // static: android.os.ServiceManager.getService -> android.os.IBinder
        result = android.os.ServiceManager.getService(v0);
        v0 = result;
        // static: android.content.pm.IPackageManager$Stub.asInterface -> android.content.pm.IPackageManager
        result = android.content.pm.IPackageManager$Stub.asInterface(v0);
        v0 = result;
        if (v0 == null) goto L_009e;
        // static: android.os.Process.myUid -> int
        result = android.os.Process.myUid();
        v1 = result;
        v2 = 100000;
        v1 /= v2;
        v2 = 0;
        // interface: android.content.pm.IPackageManager.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.pm.IPackageManager.getApplicationInfo(v0, v5, v2, v1);
        v2 = result;
        return v2;
        v2 = exception;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Failed to get ApplicationInfo for package: ";
        v8 = v4;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        v3 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "VMPPBridge";
        v8 = v4;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v4 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v3);
        v3 = 0L;
        // interface: android.content.pm.IPackageManager.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.pm.IPackageManager.getApplicationInfo(v0, v5, v3, v4, v1);
        v3 = result;
        return v3;
        v1 = new java.lang.IllegalStateException();
        v2 = "package service unavailable";
        v8 = v2;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    private static java.lang.String getCurrentProcessAbi() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0018;
        // static: android.os.Process.is64Bit -> boolean
        result = android.os.Process.is64Bit();
        v0 = result;
        goto L_004c;
        v0 = "os.arch";
        v8 = v0;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v0 = result;
        v1 = "";
        // static: java.lang.System.getProperty -> java.lang.String
        result = java.lang.System.getProperty(v0, v1);
        v0 = result;
        v1 = "64";
        v8 = v1;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v1 = result;
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v0, v1);
        v0 = result;
        // static: noxid.fox.sckit.VMPPBridge.getSupportedAbis -> java.lang.String[]
        result = noxid.fox.sckit.VMPPBridge.getSupportedAbis();
        v1 = result;
        v2 = v1.length;
        v3 = 0;
        v4 = 0;
        if (v4 >= v2) goto L_00b4;
        v5 = v0[v1];
        v6 = "arm64-v8a";
        v8 = v6;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v6 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v5);
        v6 = result;
        if (v6 != null) goto L_00a4;
        v6 = "x86_64";
        v8 = v6;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v8); // java.lang.String
        v6 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v5);
        v6 = result;
        if (v6 == null) goto L_009e;
        goto L_00a4;
        v6 = 0;
        goto L_00a6;
        v6 = 1;
        if (v6 != v0) goto L_00ac;
        return v5;
        v4 = v4 + 1;
        goto L_005a;
        v2 = v1.length;
        if (v2 != null) goto L_00c0;
        v2 = 0;
        goto L_00c4;
        v2 = v0[v1];
        return v2;
    }

    private static java.lang.String[] getSupportedAbis() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0012;
        v0 = android.os.Build.SUPPORTED_ABIS; // static java.lang.String[]
        return v0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = android.os.Build.CPU_ABI; // static java.lang.String
        if (v1 == null) goto L_003e;
        v1 = android.os.Build.CPU_ABI; // static java.lang.String
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_003e;
        v1 = android.os.Build.CPU_ABI; // static java.lang.String
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v1);
        v1 = android.os.Build.CPU_ABI2; // static java.lang.String
        if (v1 == null) goto L_0070;
        v1 = android.os.Build.CPU_ABI2; // static java.lang.String
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0070;
        v1 = android.os.Build.CPU_ABI2; // static java.lang.String
        // interface: java.util.List.contains -> boolean
        result = java.util.List.contains(v0, v1);
        v1 = result;
        if (v1 != null) goto L_0070;
        v1 = android.os.Build.CPU_ABI2; // static java.lang.String
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v1);
        v1 = 0;
        v1 = new java.lang.String[v1];
        // interface: java.util.List.toArray -> java.lang.Object[]
        result = java.util.List.toArray(v0, v1);
        v1 = result;
        v1 = (java.lang.String[]) v0;
        return v1;
    }

    private static boolean hasApp() {
        // static: android.app.ActivityThread.currentActivityThread -> android.app.ActivityThread
        result = android.app.ActivityThread.currentActivityThread();
        v0 = result;
        // virtual: android.app.ActivityThread.getApplication -> android.app.Application
        result = android.app.ActivityThread.getApplication(v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    public static void i_FFF_V(int p0, java.lang.Object p1, float p2, float p3, float p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Float.valueOf(p2); // java.lang.Float
        v2 = result;
        v0[v0] = v2;
        v1 = 2;
        result = java.lang.Float.valueOf(p3); // java.lang.Float
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Float.valueOf(p4); // java.lang.Float
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_IFJ_V(int p0, java.lang.Object p1, int p2, float p3, long p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Integer.valueOf(p2); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 2;
        result = java.lang.Float.valueOf(p3); // java.lang.Float
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Long.valueOf(p4, v8); // java.lang.Long
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_IZ_V(int p0, java.lang.Object p1, int p2, boolean p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Integer.valueOf(p2); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 2;
        result = java.lang.Boolean.valueOf(p3); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_I_V(int p0, java.lang.Object p1, int p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Integer.valueOf(p2); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object i_JIIIL_L(int p0, java.lang.Object p1, long p2, int p3, int p4, int p5, java.lang.Object p6) {
        v0 = 6;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Long.valueOf(p2, v6); // java.lang.Long
        v2 = result;
        v0[v0] = v2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 4;
        result = java.lang.Integer.valueOf(p5); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 5;
        v0[v0] = p6;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i_J_V(int p0, java.lang.Object p1, long p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Long.valueOf(p2, v6); // java.lang.Long
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_LIIIIIILZZ_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4, int p5, int p6, int p7, int p8, java.lang.Object p9, boolean p10, boolean p11) {
        v0 = 11;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 4;
        result = java.lang.Integer.valueOf(p5); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 5;
        result = java.lang.Integer.valueOf(p6); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 6;
        result = java.lang.Integer.valueOf(p7); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 7;
        result = java.lang.Integer.valueOf(p8); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 8;
        v0[v0] = p9;
        v1 = 9;
        result = java.lang.Boolean.valueOf(p10); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        v1 = 10;
        result = java.lang.Boolean.valueOf(p11); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static boolean i_LIIIIL_Z(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4, int p5, int p6, java.lang.Object p7) {
        v0 = 7;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 4;
        result = java.lang.Integer.valueOf(p5); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 5;
        result = java.lang.Integer.valueOf(p6); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 6;
        v0[v0] = p7;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
    }

    public static void i_LIII_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4, int p5) {
        v0 = 5;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 4;
        result = java.lang.Integer.valueOf(p5); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_LIIL_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4, java.lang.Object p5) {
        v0 = 5;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 4;
        v0[v0] = p5;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static int i_LII_I(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object i_LII_L(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i_LII_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object i_LIL_L(int p0, java.lang.Object p1, java.lang.Object p2, int p3, java.lang.Object p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        v0[v0] = p4;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i_LIL_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3, java.lang.Object p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        v0[v0] = p4;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_LI_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_LJL_V(int p0, java.lang.Object p1, java.lang.Object p2, long p3, java.lang.Object p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Long.valueOf(p3, v7); // java.lang.Long
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        v0[v0] = p4;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object i_LLFFF_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, float p4, float p5, float p6) {
        v0 = 6;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        result = java.lang.Float.valueOf(p4); // java.lang.Float
        v2 = result;
        v0[v0] = v2;
        v1 = 4;
        result = java.lang.Float.valueOf(p5); // java.lang.Float
        v2 = result;
        v0[v0] = v2;
        v1 = 5;
        result = java.lang.Float.valueOf(p6); // java.lang.Float
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i_LLIII_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, int p4, int p5, int p6) {
        v0 = 6;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 4;
        result = java.lang.Integer.valueOf(p5); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 5;
        result = java.lang.Integer.valueOf(p6); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void i_LLI_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, int p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object i_LLLI_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, java.lang.Object p4, int p5) {
        v0 = 5;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        v0[v0] = p4;
        v1 = 4;
        result = java.lang.Integer.valueOf(p5); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static boolean i_LLLJI_Z(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, java.lang.Object p4, long p5, int p6) {
        v0 = 6;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        v0[v0] = p4;
        v1 = 4;
        result = java.lang.Long.valueOf(p5, v9); // java.lang.Long
        v2 = result;
        v0[v0] = v2;
        v1 = 5;
        result = java.lang.Integer.valueOf(p6); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
    }

    public static void i_LLL_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, java.lang.Object p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        v0[v0] = p4;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object i_LLZ_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, boolean p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        result = java.lang.Boolean.valueOf(p4); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i_LLZ_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, boolean p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        result = java.lang.Boolean.valueOf(p4); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object i_LL_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i_LL_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static boolean i_LL_Z(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object i_L_L(int p0, java.lang.Object p1, java.lang.Object p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i_L_V(int p0, java.lang.Object p1, java.lang.Object p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static boolean i_L_Z(int p0, java.lang.Object p1, java.lang.Object p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
    }

    public static float i__F(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v0);
        v0 = result;
        return v0;
    }

    public static int i__I(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object i__L(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void i__V(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static boolean i__Z(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
    }

    public static native native void initApp(java.lang.Object p0);

    public static native native void initApp2();

    public static native native java.lang.Object invoke(int p0, java.lang.Object[] p1);

    private static void loadExternalLibrary(java.lang.String p0) {
        v11 = p0;
        v0 = "VMPPBridge";
        v14 = v0;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v0 = result;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "APK Path: ";
        v14 = v2;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v11);
        v1 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v1);
        // static: noxid.fox.sckit.VMPPBridge.getCurrentProcessAbi -> java.lang.String
        result = noxid.fox.sckit.VMPPBridge.getCurrentProcessAbi();
        v1 = result;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Current ABI: ";
        v14 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        v2 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v2);
        v2 = new java.util.zip.ZipFile();
        v2 = /* new java.util.zip.ZipFile(v11); */ java.util.zip.ZipFile.<init>(v2, v11);
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "lib/";
        v14 = v4;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v3 = result;
        v4 = "/lib";
        v14 = v4;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = noxid.fox.sckit.VMPPBridge.libraryName; // static java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        v4 = ".so";
        v14 = v4;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Library Entry Name: ";
        v14 = v5;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v3);
        v4 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v4);
        // virtual: java.util.zip.ZipFile.getEntry -> java.util.zip.ZipEntry
        result = java.util.zip.ZipFile.getEntry(v2, v3);
        v4 = result;
        if (v4 == null) goto L_02ca;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "sckit-";
        v14 = v5;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v4 = result;
        // static: java.util.UUID.randomUUID -> java.util.UUID
        result = java.util.UUID.randomUUID();
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v5 = android.system.OsConstants.MFD_CLOEXEC; // static int
        // static: android.system.Os.memfd_create -> java.io.FileDescriptor
        result = android.system.Os.memfd_create(v4, v5);
        v4 = result;
        // static: android.os.ParcelFileDescriptor.dup -> android.os.ParcelFileDescriptor
        result = android.os.ParcelFileDescriptor.dup(v4);
        v5 = result;
        noxid.fox.sckit.VMPPBridge.extractFile(v2, v3, v4);
        // virtual: android.os.ParcelFileDescriptor.getFd -> int
        result = android.os.ParcelFileDescriptor.getFd(v5);
        v6 = result;
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        v8 = "/proc/self/fd/";
        v14 = v8;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v6);
        v7 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v7 = result;
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "path=";
        v14 = v9;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v7);
        v8 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v8);
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "target=";
        v14 = v9;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v8 = result;
        // static: android.system.Os.readlink -> java.lang.String
        result = android.system.Os.readlink(v7);
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v8 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v8);
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "size=";
        v14 = v9;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v8 = result;
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v5);
        v9 = result;
        // static: android.system.Os.fstat -> android.system.StructStat
        result = android.system.Os.fstat(v9);
        v9 = result;
        v9 = v9.st_size; // long
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9, v10);
        v8 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v8);
        java.lang.System.load(v7);
        if (v5 == null) goto L_02ac;
        android.os.ParcelFileDescriptor.close(v5);
        return;
        v6 = exception;
        if (v5 == null) goto L_02c8;
        android.os.ParcelFileDescriptor.close(v5);
        goto L_02c8;
        v7 = exception;
        noxid.fox.sckit.demo.VMPPBridge$$ExternalSyntheticBackport0.m(v6, v7);
        throw v6;
        v4 = new java.lang.RuntimeException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Library not found in APK: ";
        v14 = v6;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        v5 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new java.lang.RuntimeException(v5); */ java.lang.RuntimeException.<init>(v4, v5);
        throw v4;
        v1 = exception;
        v2 = "Failed to load external library";
        v14 = v2;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v14); // java.lang.String
        v2 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v2, v1);
        v0 = new java.lang.RuntimeException();
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

    public static void loadLibrary() {
        v0 = noxid.fox.sckit.VMPPBridge.class;
        synchronized (v0) {
        v1 = "VMPPBridge";
        v5 = v1;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v5); // java.lang.String
        v1 = result;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Android SDK Version: ";
        v5 = v3;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v5); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v2 = result;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v2);
        v1 = noxid.fox.sckit.VMPPBridge.loaded; // static boolean
        if (v1 != null) goto L_0080;
        v1 = "HjkNative";
        v5 = v1;
        result = noxid.fox.sckit.VMPPBridge.decrypt(v5); // java.lang.String
        v1 = result;
        java.lang.System.loadLibrary(v1);
        v1 = noxid.fox.sckit.VMPPBridge.packageName; // static java.lang.String
        noxid.fox.sckit.VMPPBridge.setup(v1);
        v1 = 1;
        noxid.fox.sckit.VMPPBridge.loaded = v1; // static boolean
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void s_IIZJ_V(int p0, int p1, int p2, boolean p3, long p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        result = java.lang.Integer.valueOf(p1); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 1;
        result = java.lang.Integer.valueOf(p2); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 2;
        result = java.lang.Boolean.valueOf(p3); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        v1 = 3;
        result = java.lang.Long.valueOf(p4, v8); // java.lang.Long
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static void s_ILZ_V(int p0, int p1, java.lang.Object p2, boolean p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        result = java.lang.Integer.valueOf(p1); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Boolean.valueOf(p3); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static boolean s_IZ_Z(int p0, int p1, boolean p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        result = java.lang.Integer.valueOf(p1); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 1;
        result = java.lang.Boolean.valueOf(p2); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object s_I_L(int p0, int p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        result = java.lang.Integer.valueOf(p1); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void s_I_V(int p0, int p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        result = java.lang.Integer.valueOf(p1); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static int s_LII_I(int p0, java.lang.Object p1, int p2, int p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Integer.valueOf(p2); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 2;
        result = java.lang.Integer.valueOf(p3); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
    }

    public static void s_LILI_V(int p0, java.lang.Object p1, int p2, java.lang.Object p3, int p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Integer.valueOf(p2); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        result = java.lang.Integer.valueOf(p4); // java.lang.Integer
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object s_LLLL_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, java.lang.Object p4) {
        v0 = 4;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        v1 = 3;
        v0[v0] = p4;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void s_LLL_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        v0[v0] = p3;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static java.lang.Object s_LLZ_L(int p0, java.lang.Object p1, java.lang.Object p2, boolean p3) {
        v0 = 3;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        v1 = 2;
        result = java.lang.Boolean.valueOf(p3); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object s_LL_L(int p0, java.lang.Object p1, java.lang.Object p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        v0[v0] = p2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object s_LZ_L(int p0, java.lang.Object p1, boolean p2) {
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        v1 = 1;
        result = java.lang.Boolean.valueOf(p2); // java.lang.Boolean
        v2 = result;
        v0[v0] = v2;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static int s_L_I(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object s_L_L(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void s_L_V(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static boolean s_L_Z(int p0, java.lang.Object p1) {
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = p1;
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
    }

    public static java.lang.Object s__L(int p0) {
        v0 = 0;
        v0 = new java.lang.Object[v0];
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return v0;
    }

    public static void s__V(int p0) {
        v0 = 0;
        v0 = new java.lang.Object[v0];
        // static: noxid.fox.sckit.VMPPBridge.invoke -> java.lang.Object
        result = noxid.fox.sckit.VMPPBridge.invoke(p0, v0);
        v0 = result;
        return;
    }

    public static native native void setup(java.lang.String p0);

}
