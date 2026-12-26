package androidx.multidex;

// Decompiled from: Landroidx/multidex/MultiDex;
public final class MultiDex {

    // --- Static Fields ---
    private static java.lang.String CODE_CACHE_NAME;
    private static java.lang.String CODE_CACHE_SECONDARY_FOLDER_NAME;
    private static final boolean IS_VM_MULTIDEX_CAPABLE;
    private static final int MAX_SUPPORTED_SDK_VERSION;
    private static final int MIN_SDK_VERSION;
    private static java.lang.String NO_KEY_PREFIX;
    private static java.lang.String OLD_SECONDARY_FOLDER_NAME;
    static java.lang.String TAG;
    private static final int VM_WITH_MULTIDEX_VERSION_MAJOR;
    private static final int VM_WITH_MULTIDEX_VERSION_MINOR;
    private static final java.util.Set installedApk;

    static {
        v0 = "code_cache";
        androidx.multidex.MultiDex.CODE_CACHE_NAME = v0; // static java.lang.String
        v0 = "secondary-dexes";
        androidx.multidex.MultiDex.CODE_CACHE_SECONDARY_FOLDER_NAME = v0; // static java.lang.String
        v0 = "";
        androidx.multidex.MultiDex.NO_KEY_PREFIX = v0; // static java.lang.String
        v0 = "secondary-dexes";
        androidx.multidex.MultiDex.OLD_SECONDARY_FOLDER_NAME = v0; // static java.lang.String
        v0 = "MultiDex";
        androidx.multidex.MultiDex.TAG = v0; // static java.lang.String
        v0 = new java.util.HashSet();
        v0 = /* new java.util.HashSet(); */ java.util.HashSet.<init>(v0);
        androidx.multidex.MultiDex.installedApk = v0; // static java.util.Set
        v0 = "java.vm.version";
        // static: java.lang.System.getProperty -> java.lang.String
        result = java.lang.System.getProperty(v0);
        v0 = result;
        // static: androidx.multidex.MultiDex.isVMMultidexCapable -> boolean
        result = androidx.multidex.MultiDex.isVMMultidexCapable(v0);
        v0 = result;
        androidx.multidex.MultiDex.IS_VM_MULTIDEX_CAPABLE = v0; // static boolean
        return;
    }

    private void MultiDex() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static java.lang.reflect.Field access$000(java.lang.Object p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        // static: androidx.multidex.MultiDex.findField -> java.lang.reflect.Field
        result = androidx.multidex.MultiDex.findField(v1, v2);
        v0 = result;
        return v0;
    }

    static void access$100(java.lang.Object p0, java.lang.String p1, java.lang.Object[] p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        androidx.multidex.MultiDex.expandFieldArray(v0, v1, v2);
        return;
    }

    static java.lang.reflect.Method access$200(java.lang.Object p0, java.lang.String p1, java.lang.Class[] p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // static: androidx.multidex.MultiDex.findMethod -> java.lang.reflect.Method
        result = androidx.multidex.MultiDex.findMethod(v1, v2, v3);
        v0 = result;
        return v0;
    }

    private static void clearOldDexDir(android.content.Context p0) {
        v9 = p0;
        v0 = new java.io.File();
        // virtual: android.content.Context.getFilesDir -> java.io.File
        result = android.content.Context.getFilesDir(v9);
        v1 = result;
        v2 = "secondary-dexes";
        v0 = /* new java.io.File(v1, v2); */ java.io.File.<init>(v0, v1, v2);
        // virtual: java.io.File.isDirectory -> boolean
        result = java.io.File.isDirectory(v0);
        v1 = result;
        if (v1 == null) goto L_01f6;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Clearing old secondary dex dir (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ").";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v3 = "MultiDex";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v1);
        // virtual: java.io.File.listFiles -> java.io.File[]
        result = java.io.File.listFiles(v0);
        v1 = result;
        if (v1 != null) goto L_00b2;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Failed to list secondary dex dir content (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v2);
        return;
        v2 = v1.length;
        v4 = 0;
        if (v4 >= v2) goto L_0184;
        v5 = v0[v1];
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Trying to delete old file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v5);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = " of size ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.io.File.length -> long
        result = java.io.File.length(v5);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v6);
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v5);
        v6 = result;
        if (v6 != null) goto L_014a;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Failed to delete old file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v5);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v6);
        goto L_017c;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Deleted old file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v5);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v6);
        v4 = v4 + 1;
        goto L_00b6;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        v2 = result;
        if (v2 != null) goto L_01c4;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v4 = "Failed to delete secondary dex dir ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v2);
        goto L_01f6;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v4 = "Deleted old secondary dex dir ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v0);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v3, v2);
        return;
    }

    private static void doInstallation(android.content.Context p0, java.io.File p1, java.io.File p2, java.lang.String p3, java.lang.String p4, boolean p5) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v14 = p5;
        v0 = androidx.multidex.MultiDex.installedApk; // static java.util.Set
        synchronized (v0) {
        // interface: java.util.Set.contains -> boolean
        result = java.util.Set.contains(v0, v10);
        v1 = result;
        if (v1 == null) goto L_002e;
        } // end synchronized v0
        return;
        // interface: java.util.Set.add -> boolean
        result = java.util.Set.add(v0, v10);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 20;
        if (v1 <= v2) goto L_00ca;
        v1 = "MultiDex";
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "MultiDex is not guaranteed to work in SDK version ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ": SDK version higher than ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = " should be backed by ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = "runtime with built-in multidex capabilty but it's not the ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = "case here: java.vm.version=\"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = "java.vm.version";
        // static: java.lang.System.getProperty -> java.lang.String
        result = java.lang.System.getProperty(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = "\"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        // static: androidx.multidex.MultiDex.getDexClassloader -> java.lang.ClassLoader
        result = androidx.multidex.MultiDex.getDexClassloader(v9);
        v1 = result;
        if (v1 != null) goto L_00da;
        } // end synchronized v0
        return;
        androidx.multidex.MultiDex.clearOldDexDir(v9);
        goto L_00f6;
        v2 = exception;
        v3 = "MultiDex";
        v4 = "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v4, v2);
        // static: androidx.multidex.MultiDex.getDexDir -> java.io.File
        result = androidx.multidex.MultiDex.getDexDir(v9, v11, v12);
        v2 = result;
        v3 = new androidx.multidex.MultiDexExtractor();
        v3 = /* new androidx.multidex.MultiDexExtractor(v10, v2); */ androidx.multidex.MultiDexExtractor.<init>(v3, v10, v2);
        v4 = 0;
        v5 = 0;
        // virtual: androidx.multidex.MultiDexExtractor.load -> java.util.List
        result = androidx.multidex.MultiDexExtractor.load(v3, v9, v13, v5);
        v5 = result;
        androidx.multidex.MultiDex.installSecondaryDexes(v1, v2, v5);
        goto L_0146;
        v6 = exception;
        if (v14 == null) goto L_0160;
        v7 = "MultiDex";
        v8 = "Failed to install extracted secondary dex files, retrying with forced extraction";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v7, v8, v6);
        v7 = 1;
        // virtual: androidx.multidex.MultiDexExtractor.load -> java.util.List
        result = androidx.multidex.MultiDexExtractor.load(v3, v9, v13, v7);
        v7 = result;
        v5 = v7;
        androidx.multidex.MultiDex.installSecondaryDexes(v1, v2, v5);
        androidx.multidex.MultiDexExtractor.close(v3);
        goto L_0154;
        v5 = exception;
        v4 = v5;
        if (v4 != null) goto L_015c;
        } // end synchronized v0
        return;
        throw v4;
        throw v6;
        v5 = exception;
        androidx.multidex.MultiDexExtractor.close(v3);
        goto L_0172;
        v6 = exception;
        v4 = v6;
        throw v5;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private static void expandFieldArray(java.lang.Object p0, java.lang.String p1, java.lang.Object[] p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        // static: androidx.multidex.MultiDex.findField -> java.lang.reflect.Field
        result = androidx.multidex.MultiDex.findField(v6, v7);
        v0 = result;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v6);
        v1 = result;
        v1 = (java.lang.Object[]) v0;
        v1 = (java.lang.Object[]) v0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v1);
        v2 = result;
        // virtual: java.lang.Class.getComponentType -> java.lang.Class
        result = java.lang.Class.getComponentType(v2);
        v2 = result;
        v3 = v1.length;
        v4 = v8.length;
        v3 += v4;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v2, v3);
        v2 = result;
        v2 = (java.lang.Object[]) v0;
        v2 = (java.lang.Object[]) v0;
        v3 = v1.length;
        v4 = 0;
        java.lang.System.arraycopy(v1, v4, v2, v4, v3);
        v3 = v1.length;
        v5 = v8.length;
        java.lang.System.arraycopy(v8, v4, v2, v3, v5);
        java.lang.reflect.Field.set(v0, v6, v2);
        return;
    }

    private static java.lang.reflect.Field findField(java.lang.Object p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v0 = result;
        if (v0 == null) goto L_003e;
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v4);
        v1 = result;
        // virtual: java.lang.reflect.Field.isAccessible -> boolean
        result = java.lang.reflect.Field.isAccessible(v1);
        v2 = result;
        if (v2 != null) goto L_0030;
        v2 = 1;
        java.lang.reflect.Field.setAccessible(v1, v2);
        return v1;
        v1 = exception;
        // virtual: java.lang.Class.getSuperclass -> java.lang.Class
        result = java.lang.Class.getSuperclass(v0);
        v0 = result;
        goto L_0010;
        v0 = new java.lang.NoSuchFieldException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Field ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " not found in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.NoSuchFieldException(v1); */ java.lang.NoSuchFieldException.<init>(v0, v1);
        throw v0;
    }

    private static java.lang.reflect.Method findMethod(java.lang.Object p0, java.lang.String p1, java.lang.Class[] p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v0 = result;
        if (v0 == null) goto L_0042;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v4, v5);
        v1 = result;
        // virtual: java.lang.reflect.Method.isAccessible -> boolean
        result = java.lang.reflect.Method.isAccessible(v1);
        v2 = result;
        if (v2 != null) goto L_0034;
        v2 = 1;
        java.lang.reflect.Method.setAccessible(v1, v2);
        return v1;
        v1 = exception;
        // virtual: java.lang.Class.getSuperclass -> java.lang.Class
        result = java.lang.Class.getSuperclass(v0);
        v0 = result;
        goto L_0014;
        v0 = new java.lang.NoSuchMethodException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Method ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " with parameters ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: java.util.Arrays.asList -> java.util.List
        result = java.util.Arrays.asList(v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " not found in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.NoSuchMethodException(v1); */ java.lang.NoSuchMethodException.<init>(v0, v1);
        throw v0;
    }

    private static android.content.pm.ApplicationInfo getApplicationInfo(android.content.Context p0) {
        v3 = p0;
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v3);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = "MultiDex";
        v2 = "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        v1 = 0;
        return v1;
    }

    private static java.lang.ClassLoader getDexClassloader(android.content.Context p0) {
        v5 = p0;
        v0 = "MultiDex";
        v1 = 0;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v5);
        v2 = result;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 14;
        if (v3 < v4) goto L_002c;
        v3 = (v2 instanceof dalvik.system.BaseDexClassLoader) ? 1 : 0;
        if (v3 == null) goto L_003e;
        return v2;
        v3 = (v2 instanceof dalvik.system.DexClassLoader) ? 1 : 0;
        if (v3 != null) goto L_004c;
        v3 = (v2 instanceof dalvik.system.PathClassLoader) ? 1 : 0;
        if (v3 == null) goto L_003e;
        goto L_004c;
        v3 = "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v3);
        return v1;
        return v2;
        v2 = exception;
        v3 = "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v3, v2);
        return v1;
    }

    private static java.io.File getDexDir(android.content.Context p0, java.io.File p1, java.lang.String p2) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = new java.io.File();
        v1 = "code_cache";
        v0 = /* new java.io.File(v6, v1); */ java.io.File.<init>(v0, v6, v1);
        androidx.multidex.MultiDex.mkdirChecked(v0);
        goto L_0040;
        v2 = exception;
        v3 = new java.io.File();
        // virtual: android.content.Context.getFilesDir -> java.io.File
        result = android.content.Context.getFilesDir(v5);
        v4 = result;
        v3 = /* new java.io.File(v4, v1); */ java.io.File.<init>(v3, v4, v1);
        v0 = v3;
        androidx.multidex.MultiDex.mkdirChecked(v0);
        v1 = new java.io.File();
        v1 = /* new java.io.File(v0, v7); */ java.io.File.<init>(v1, v0, v7);
        androidx.multidex.MultiDex.mkdirChecked(v1);
        return v1;
    }

    public static void install(android.content.Context p0) {
        v8 = p0;
        v0 = "MultiDex";
        v1 = "Installing application";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        v1 = androidx.multidex.MultiDex.IS_VM_MULTIDEX_CAPABLE; // static boolean
        if (v1 == null) goto L_002c;
        v1 = "VM has multidex support, MultiDex support library is disabled.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 4;
        if (v1 < v2) goto L_00e2;
        // static: androidx.multidex.MultiDex.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = androidx.multidex.MultiDex.getApplicationInfo(v8);
        v1 = result;
        if (v1 != null) goto L_0050;
        v2 = "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v2);
        return;
        v3 = new java.io.File();
        v2 = v1.sourceDir; // java.lang.String
        v3 = /* new java.io.File(v2); */ java.io.File.<init>(v3, v2);
        v4 = new java.io.File();
        v2 = v1.dataDir; // java.lang.String
        v4 = /* new java.io.File(v2); */ java.io.File.<init>(v4, v2);
        v5 = "secondary-dexes";
        v6 = "";
        v7 = 1;
        v2 = v8;
        androidx.multidex.MultiDex.doInstallation(v2, v3, v4, v5, v6, v7);
        v1 = "install done";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
        v1 = exception;
        v2 = "MultiDex installation failure";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v2, v1);
        v0 = new java.lang.RuntimeException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "MultiDex installation failed (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.Exception.getMessage -> java.lang.String
        result = java.lang.Exception.getMessage(v1);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ").";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v0 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v0, v2);
        throw v0;
        v0 = new java.lang.RuntimeException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v3 = "MultiDex installation failed. SDK ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = " is unsupported. Min SDK version is ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ".";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

    public static void installInstrumentation(android.content.Context p0, android.content.Context p1) {
        v16 = p0;
        v17 = p1;
        v1 = "MultiDex";
        v0 = "Installing instrumentation";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        v0 = androidx.multidex.MultiDex.IS_VM_MULTIDEX_CAPABLE; // static boolean
        if (v0 == null) goto L_0030;
        v0 = "VM has multidex support, MultiDex support library is disabled.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = ".";
        v3 = 4;
        if (v0 < v3) goto L_0170;
        result = androidx.multidex.MultiDex.getApplicationInfo(v16); // android.content.pm.ApplicationInfo
        v0 = result;
        if (v0 != null) goto L_005a;
        v2 = "No ApplicationInfo available for instrumentation, i.e. running on a test Context: MultiDex support library is disabled.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
        result = androidx.multidex.MultiDex.getApplicationInfo(v17); // android.content.pm.ApplicationInfo
        v3 = result;
        if (v3 != null) goto L_0074;
        v2 = "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        result = android.content.Context.getPackageName(v16); // java.lang.String
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v2 = result;
        v6 = new java.io.File();
        v4 = v3.dataDir; // java.lang.String
        v6 = /* new java.io.File(v4); */ java.io.File.<init>(v6, v4);
        v5 = new java.io.File();
        v4 = v0.sourceDir; // java.lang.String
        v5 = /* new java.io.File(v4); */ java.io.File.<init>(v5, v4);
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        v7 = "secondary-dexes";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v7 = result;
        v9 = 0;
        v4 = v17;
        v8 = v2;
        androidx.multidex.MultiDex.doInstallation(v4, v5, v6, v7, v8, v9);
        v11 = new java.io.File();
        v4 = v3.sourceDir; // java.lang.String
        v11 = /* new java.io.File(v4); */ java.io.File.<init>(v11, v4);
        v13 = "secondary-dexes";
        v14 = "";
        v15 = 0;
        v10 = v17;
        v12 = v6;
        androidx.multidex.MultiDex.doInstallation(v10, v11, v12, v13, v14, v15);
        v0 = "Installation done";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        return;
        v0 = exception;
        v2 = "MultiDex installation failure";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        v1 = new java.lang.RuntimeException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "MultiDex installation failed (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.Exception.getMessage -> java.lang.String
        result = java.lang.Exception.getMessage(v0);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ").";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v0 = new java.lang.RuntimeException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v4 = "MultiDex installation failed. SDK ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v4 = " is unsupported. Min SDK version is ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

    private static void installSecondaryDexes(java.lang.ClassLoader p0, java.io.File p1, java.util.List p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v4);
        v0 = result;
        if (v0 != null) goto L_0046;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_002c;
        androidx.multidex.MultiDex$V19.install(v2, v4, v3);
        goto L_0046;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 14;
        if (v0 < v1) goto L_0040;
        androidx.multidex.MultiDex$V14.install(v2, v4);
        goto L_0046;
        androidx.multidex.MultiDex$V4.install(v2, v4);
        return;
    }

    static boolean isVMMultidexCapable(java.lang.String p0) {
        v8 = p0;
        v0 = 0;
        if (v8 == null) goto L_007a;
        v1 = new java.util.StringTokenizer();
        v2 = ".";
        v1 = /* new java.util.StringTokenizer(v8, v2); */ java.util.StringTokenizer.<init>(v1, v8, v2);
        // virtual: java.util.StringTokenizer.hasMoreTokens -> boolean
        result = java.util.StringTokenizer.hasMoreTokens(v1);
        v2 = result;
        v3 = 0;
        if (v2 == null) goto L_0032;
        // virtual: java.util.StringTokenizer.nextToken -> java.lang.String
        result = java.util.StringTokenizer.nextToken(v1);
        v2 = result;
        goto L_0034;
        v2 = v3;
        // virtual: java.util.StringTokenizer.hasMoreTokens -> boolean
        result = java.util.StringTokenizer.hasMoreTokens(v1);
        v4 = result;
        if (v4 == null) goto L_0048;
        // virtual: java.util.StringTokenizer.nextToken -> java.lang.String
        result = java.util.StringTokenizer.nextToken(v1);
        v3 = result;
        if (v2 == null) goto L_007a;
        if (v3 == null) goto L_007a;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v2);
        v4 = result;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v3);
        v5 = result;
        v6 = 1;
        v7 = 2;
        if (v4 > v7) goto L_0074;
        if (v4 != v7) goto L_0072;
        if (v5 < v6) goto L_0072;
        goto L_0074;
        v6 = 0;
        v0 = v6;
        goto L_007a;
        v4 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "VM with version ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v8);
        if (v0 == null) goto L_00a2;
        v2 = " has multidex support";
        goto L_00a8;
        v2 = " does not have multidex support";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "MultiDex";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v1);
        return v0;
    }

    private static void mkdirChecked(java.io.File p0) {
        v4 = p0;
        // virtual: java.io.File.mkdir -> boolean
        result = java.io.File.mkdir(v4);
        // virtual: java.io.File.isDirectory -> boolean
        result = java.io.File.isDirectory(v4);
        v0 = result;
        if (v0 != null) goto L_0150;
        // virtual: java.io.File.getParentFile -> java.io.File
        result = java.io.File.getParentFile(v4);
        v0 = result;
        v1 = "Failed to create dir ";
        v2 = "MultiDex";
        if (v0 != null) goto L_006a;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v1 = ". Parent file is null.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v1 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1);
        goto L_0118;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v1 = ". parent file is a dir ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.io.File.isDirectory -> boolean
        result = java.io.File.isDirectory(v0);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v1 = ", a file ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.io.File.isFile -> boolean
        result = java.io.File.isFile(v0);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v1 = ", exists ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v0);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v1 = ", readable ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.io.File.canRead -> boolean
        result = java.io.File.canRead(v0);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        v1 = ", writable ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.io.File.canWrite -> boolean
        result = java.io.File.canWrite(v0);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v1 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1);
        v1 = new java.io.IOException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Failed to create directory ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.io.IOException(v2); */ java.io.IOException.<init>(v1, v2);
        throw v1;
        return;
    }

}
