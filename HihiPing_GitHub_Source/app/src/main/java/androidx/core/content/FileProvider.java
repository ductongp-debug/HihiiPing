package androidx.core.content;

// Decompiled from: Landroidx/core/content/FileProvider;
public class FileProvider extends android.content.ContentProvider {

    // --- Static Fields ---
    private static java.lang.String ATTR_NAME;
    private static java.lang.String ATTR_PATH;
    private static final java.lang.String[] COLUMNS;
    private static final java.io.File DEVICE_ROOT;
    private static java.lang.String META_DATA_FILE_PROVIDER_PATHS;
    private static java.lang.String TAG_CACHE_PATH;
    private static java.lang.String TAG_EXTERNAL;
    private static java.lang.String TAG_EXTERNAL_CACHE;
    private static java.lang.String TAG_EXTERNAL_FILES;
    private static java.lang.String TAG_EXTERNAL_MEDIA;
    private static java.lang.String TAG_FILES_PATH;
    private static java.lang.String TAG_ROOT_PATH;
    private static java.util.HashMap sCache;

    // --- Instance Fields ---
    private androidx.core.content.FileProvider$PathStrategy mStrategy;

    static {
        v0 = "name";
        androidx.core.content.FileProvider.ATTR_NAME = v0; // static java.lang.String
        v0 = "path";
        androidx.core.content.FileProvider.ATTR_PATH = v0; // static java.lang.String
        v0 = "android.support.FILE_PROVIDER_PATHS";
        androidx.core.content.FileProvider.META_DATA_FILE_PROVIDER_PATHS = v0; // static java.lang.String
        v0 = "cache-path";
        androidx.core.content.FileProvider.TAG_CACHE_PATH = v0; // static java.lang.String
        v0 = "external-path";
        androidx.core.content.FileProvider.TAG_EXTERNAL = v0; // static java.lang.String
        v0 = "external-cache-path";
        androidx.core.content.FileProvider.TAG_EXTERNAL_CACHE = v0; // static java.lang.String
        v0 = "external-files-path";
        androidx.core.content.FileProvider.TAG_EXTERNAL_FILES = v0; // static java.lang.String
        v0 = "external-media-path";
        androidx.core.content.FileProvider.TAG_EXTERNAL_MEDIA = v0; // static java.lang.String
        v0 = "files-path";
        androidx.core.content.FileProvider.TAG_FILES_PATH = v0; // static java.lang.String
        v0 = "root-path";
        androidx.core.content.FileProvider.TAG_ROOT_PATH = v0; // static java.lang.String
        v0 = "_display_name";
        v1 = "_size";
        // filled-new-array java.lang.String[](v0, v1)
        v0 = result;
        androidx.core.content.FileProvider.COLUMNS = v0; // static java.lang.String[]
        v0 = new java.io.File();
        v1 = "/";
        v0 = /* new java.io.File(v1); */ java.io.File.<init>(v0, v1);
        androidx.core.content.FileProvider.DEVICE_ROOT = v0; // static java.io.File
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        androidx.core.content.FileProvider.sCache = v0; // static java.util.HashMap
        return;
    }

    public void FileProvider() {
        v0 = this;
        v0 = /* new android.content.ContentProvider(); */ android.content.ContentProvider.<init>(v0);
        return;
    }

    private static java.io.File buildPath(java.io.File p0, java.lang.String[] p1) {
        v5 = p0;
        v6 = p1;
        v0 = v5;
        v1 = v6.length;
        v2 = 0;
        if (v2 >= v1) goto L_002c;
        v3 = v0[v6];
        if (v3 == null) goto L_0026;
        v4 = new java.io.File();
        v4 = /* new java.io.File(v0, v3); */ java.io.File.<init>(v4, v0, v3);
        v0 = v4;
        v2 = v2 + 1;
        goto L_000e;
        return v0;
    }

    private static java.lang.Object[] copyOf(java.lang.Object[] p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = new java.lang.Object[v3];
        v1 = 0;
        java.lang.System.arraycopy(v2, v1, v0, v1, v3);
        return v0;
    }

    private static java.lang.String[] copyOf(java.lang.String[] p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = new java.lang.String[v3];
        v1 = 0;
        java.lang.System.arraycopy(v2, v1, v0, v1, v3);
        return v0;
    }

    private static androidx.core.content.FileProvider$PathStrategy getPathStrategy(android.content.Context p0, java.lang.String p1) {
        v5 = p0;
        v6 = p1;
        v0 = androidx.core.content.FileProvider.sCache; // static java.util.HashMap
        synchronized (v0) {
        v1 = 0;
        v2 = androidx.core.content.FileProvider.sCache; // static java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v2, v6);
        v2 = result;
        v2 = (androidx.core.content.FileProvider$PathStrategy) v0;
        v1 = v2;
        if (v1 != null) goto L_0066;
        // static: androidx.core.content.FileProvider.parsePathStrategy -> androidx.core.content.FileProvider$PathStrategy
        result = androidx.core.content.FileProvider.parsePathStrategy(v5, v6);
        v2 = result;
        v1 = v2;
        v2 = androidx.core.content.FileProvider.sCache; // static java.util.HashMap
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v2, v6, v1);
        goto L_0066;
        v2 = exception;
        v3 = new java.lang.IllegalArgumentException();
        v4 = "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data";
        v3 = /* new java.lang.IllegalArgumentException(v4, v2); */ java.lang.IllegalArgumentException.<init>(v3, v4, v2);
        throw v3;
        v2 = exception;
        v3 = new java.lang.IllegalArgumentException();
        v4 = "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data";
        v3 = /* new java.lang.IllegalArgumentException(v4, v2); */ java.lang.IllegalArgumentException.<init>(v3, v4, v2);
        throw v3;
        } // end synchronized v0
        return v1;
        v2 = exception;
        } // end synchronized v0
        throw v2;
        v2 = exception;
        goto L_006c;
    }

    public static android.net.Uri getUriForFile(android.content.Context p0, java.lang.String p1, java.io.File p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.core.content.FileProvider.getPathStrategy -> androidx.core.content.FileProvider$PathStrategy
        result = androidx.core.content.FileProvider.getPathStrategy(v2, v3);
        v0 = result;
        // interface: androidx.core.content.FileProvider$PathStrategy.getUriForFile -> android.net.Uri
        result = androidx.core.content.FileProvider$PathStrategy.getUriForFile(v0, v4);
        v1 = result;
        return v1;
    }

    private static int modeToMode(java.lang.String p0) {
        v3 = p0;
        v0 = "r";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 2.524354896707238e-29f; // 0x10000000
        goto L_00c0;
        v0 = "w";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 != null) goto L_00bc;
        v0 = "wt";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0044;
        goto L_00bc;
        v0 = "wa";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_005c;
        v0 = 1.1368683772161603e-13f; // 0x2a000000
        goto L_00c0;
        v0 = "rw";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0074;
        v0 = 3.0517578125e-05f; // 0x38000000
        goto L_00c0;
        v0 = "rwt";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_008c;
        v0 = 0.0078125f; // 0x3c000000
        goto L_00c0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Invalid mode: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = 1.8189894035458565e-12f; // 0x2c000000
        return v0;
    }

    private static androidx.core.content.FileProvider$PathStrategy parsePathStrategy(android.content.Context p0, java.lang.String p1) {
        v12 = p0;
        v13 = p1;
        v0 = new androidx.core.content.FileProvider$SimplePathStrategy();
        v0 = /* new androidx.core.content.FileProvider$SimplePathStrategy(v13); */ androidx.core.content.FileProvider$SimplePathStrategy.<init>(v0, v13);
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v12);
        v1 = result;
        v2 = 128;
        // virtual: android.content.pm.PackageManager.resolveContentProvider -> android.content.pm.ProviderInfo
        result = android.content.pm.PackageManager.resolveContentProvider(v1, v13, v2);
        v1 = result;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v12);
        v2 = result;
        v3 = "android.support.FILE_PROVIDER_PATHS";
        // virtual: android.content.pm.ProviderInfo.loadXmlMetaData -> android.content.res.XmlResourceParser
        result = android.content.pm.ProviderInfo.loadXmlMetaData(v1, v2, v3);
        v2 = result;
        if (v2 == null) goto L_018e;
        // interface: android.content.res.XmlResourceParser.next -> int
        result = android.content.res.XmlResourceParser.next(v2);
        v3 = result;
        v4 = v3;
        v5 = 1;
        if (v3 == v5) goto L_018c;
        v3 = 2;
        if (v4 != v3) goto L_0042;
        // interface: android.content.res.XmlResourceParser.getName -> java.lang.String
        result = android.content.res.XmlResourceParser.getName(v2);
        v3 = result;
        v6 = 0;
        v7 = "name";
        // interface: android.content.res.XmlResourceParser.getAttributeValue -> java.lang.String
        result = android.content.res.XmlResourceParser.getAttributeValue(v2, v6, v7);
        v7 = result;
        v8 = "path";
        // interface: android.content.res.XmlResourceParser.getAttributeValue -> java.lang.String
        result = android.content.res.XmlResourceParser.getAttributeValue(v2, v6, v8);
        v8 = result;
        v9 = 0;
        v10 = "root-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v3);
        v10 = result;
        v11 = 0;
        if (v10 == null) goto L_009c;
        v9 = androidx.core.content.FileProvider.DEVICE_ROOT; // static java.io.File
        goto L_016e;
        v10 = "files-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v3);
        v10 = result;
        if (v10 == null) goto L_00ba;
        // virtual: android.content.Context.getFilesDir -> java.io.File
        result = android.content.Context.getFilesDir(v12);
        v9 = result;
        goto L_016e;
        v10 = "cache-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v3);
        v10 = result;
        if (v10 == null) goto L_00d6;
        // virtual: android.content.Context.getCacheDir -> java.io.File
        result = android.content.Context.getCacheDir(v12);
        v9 = result;
        goto L_016e;
        v10 = "external-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v3);
        v10 = result;
        if (v10 == null) goto L_00f2;
        // static: android.os.Environment.getExternalStorageDirectory -> java.io.File
        result = android.os.Environment.getExternalStorageDirectory();
        v9 = result;
        goto L_016e;
        v10 = "external-files-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v3);
        v10 = result;
        if (v10 == null) goto L_0118;
        // static: androidx.core.content.ContextCompat.getExternalFilesDirs -> java.io.File[]
        result = androidx.core.content.ContextCompat.getExternalFilesDirs(v12, v6);
        v6 = result;
        v10 = v6.length;
        if (v10 <= 0) goto L_0116;
        v9 = v0[v6];
        goto L_016e;
        v6 = "external-cache-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v6 = result;
        if (v6 == null) goto L_013e;
        // static: androidx.core.content.ContextCompat.getExternalCacheDirs -> java.io.File[]
        result = androidx.core.content.ContextCompat.getExternalCacheDirs(v12);
        v6 = result;
        v10 = v6.length;
        if (v10 <= 0) goto L_013c;
        v9 = v0[v6];
        goto L_016e;
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        v10 = 21;
        if (v6 < v10) goto L_013c;
        v6 = "external-media-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v6 = result;
        if (v6 == null) goto L_016e;
        // virtual: android.content.Context.getExternalMediaDirs -> java.io.File[]
        result = android.content.Context.getExternalMediaDirs(v12);
        v6 = result;
        v10 = v6.length;
        if (v10 <= 0) goto L_016e;
        v9 = v0[v6];
        if (v9 == null) goto L_0188;
        v5 = new java.lang.String[v5];
        v0[v5] = v8;
        // static: androidx.core.content.FileProvider.buildPath -> java.io.File
        result = androidx.core.content.FileProvider.buildPath(v9, v5);
        v5 = result;
        androidx.core.content.FileProvider$SimplePathStrategy.addRoot(v0, v7, v5);
        goto L_0042;
        return v0;
        v3 = new java.lang.IllegalArgumentException();
        v4 = "Missing android.support.FILE_PROVIDER_PATHS meta-data";
        v3 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v3, v4);
        throw v3;
    }

    public void setTintList(android.content.res.ColorStateList p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        android.content.ContentProvider.attachInfo(v2, v3, v4);
        v0 = v4.exported; // boolean
        if (v0 != null) goto L_0046;
        v0 = v4.grantUriPermissions; // boolean
        if (v0 == null) goto L_0034;
        v0 = v4.authority; // java.lang.String
        // static: androidx.core.content.FileProvider.getPathStrategy -> androidx.core.content.FileProvider$PathStrategy
        result = androidx.core.content.FileProvider.getPathStrategy(v3, v0);
        v0 = result;
        v2.mStrategy = v0; // androidx.core.content.FileProvider$PathStrategy
        return;
        v0 = new java.lang.SecurityException();
        v1 = "Provider must grant uri permissions";
        v0 = /* new java.lang.SecurityException(v1); */ java.lang.SecurityException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.SecurityException();
        v1 = "Provider must not be exported";
        v0 = /* new java.lang.SecurityException(v1); */ java.lang.SecurityException.<init>(v0, v1);
        throw v0;
    }

    public boolean shouldDrawText() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mStrategy; // androidx.core.content.FileProvider$PathStrategy
        // interface: androidx.core.content.FileProvider$PathStrategy.getFileForUri -> java.io.File
        result = androidx.core.content.FileProvider$PathStrategy.getFileForUri(v0, v3);
        v0 = result;
        // virtual: java.io.File.delete -> boolean
        result = java.io.File.delete(v0);
        v1 = result;
        return v1;
    }

    public boolean showsChipIcon() {
        v4 = this;
        v5 = v10;
        v0 = v4.mStrategy; // androidx.core.content.FileProvider$PathStrategy
        // interface: androidx.core.content.FileProvider$PathStrategy.getFileForUri -> java.io.File
        result = androidx.core.content.FileProvider$PathStrategy.getFileForUri(v0, v5);
        v0 = result;
        // virtual: java.io.File.getName -> java.lang.String
        result = java.io.File.getName(v0);
        v1 = result;
        v2 = 46;
        // virtual: java.lang.String.lastIndexOf -> int
        result = java.lang.String.lastIndexOf(v1, v2);
        v1 = result;
        if (v1 < 0) goto L_0056;
        // virtual: java.io.File.getName -> java.lang.String
        result = java.io.File.getName(v0);
        v2 = result;
        v3 = v1 + 1;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v2, v3);
        v2 = result;
        // static: android.webkit.MimeTypeMap.getSingleton -> android.webkit.MimeTypeMap
        result = android.webkit.MimeTypeMap.getSingleton();
        v3 = result;
        // virtual: android.webkit.MimeTypeMap.getMimeTypeFromExtension -> java.lang.String
        result = android.webkit.MimeTypeMap.getMimeTypeFromExtension(v3, v2);
        v3 = result;
        if (v3 == null) goto L_0056;
        return v3;
        v2 = "application/octet-stream";
        return v2;
    }

    public void unapplyChildDrawable(android.graphics.drawable.Drawable p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "No external inserts";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void updateCompatRippleColor() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void FileProvider(com.google.android.material.chip.ChipGroup p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        v0 = v3.mStrategy; // androidx.core.content.FileProvider$PathStrategy
        // interface: androidx.core.content.FileProvider$PathStrategy.getFileForUri -> java.io.File
        result = androidx.core.content.FileProvider$PathStrategy.getFileForUri(v0, v4);
        v0 = result;
        // static: androidx.core.content.FileProvider.modeToMode -> int
        result = androidx.core.content.FileProvider.modeToMode(v5);
        v1 = result;
        // static: android.os.ParcelFileDescriptor.open -> android.os.ParcelFileDescriptor
        result = android.os.ParcelFileDescriptor.open(v0, v1);
        v2 = result;
        return v2;
    }

    public void onCheckedChanged(android.widget.CompoundButton p0, boolean p1) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = v22;
        v14 = v23;
        v15 = v24;
        v0 = v10.mStrategy; // androidx.core.content.FileProvider$PathStrategy
        // interface: androidx.core.content.FileProvider$PathStrategy.getFileForUri -> java.io.File
        result = androidx.core.content.FileProvider$PathStrategy.getFileForUri(v0, v11);
        v0 = result;
        if (v12 != null) goto L_002c;
        v12 = androidx.core.content.FileProvider.COLUMNS; // static java.lang.String[]
        v1 = v12.length;
        v1 = new java.lang.String[v1];
        v2 = v12.length;
        v2 = new java.lang.Object[v2];
        v3 = 0;
        v4 = v12.length;
        v5 = 0;
        if (v5 >= v4) goto L_00a6;
        v6 = v0[v12];
        v7 = "_display_name";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v6);
        v8 = result;
        if (v8 == null) goto L_0070;
        v0[v1] = v7;
        v7 = v3 + 1;
        // virtual: java.io.File.getName -> java.lang.String
        result = java.io.File.getName(v0);
        v8 = result;
        v0[v2] = v8;
        v3 = v7;
        goto L_00a0;
        v7 = "_size";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v6);
        v8 = result;
        if (v8 == null) goto L_00a0;
        v0[v1] = v7;
        v7 = v3 + 1;
        // virtual: java.io.File.length -> long
        result = java.io.File.length(v0);
        v8 = result;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v8, v9);
        v8 = result;
        v0[v2] = v8;
        v3 = v7;
        v5 = v5 + 1;
        goto L_003e;
        // static: androidx.core.content.FileProvider.copyOf -> java.lang.String[]
        result = androidx.core.content.FileProvider.copyOf(v1, v3);
        v1 = result;
        // static: androidx.core.content.FileProvider.copyOf -> java.lang.Object[]
        result = androidx.core.content.FileProvider.copyOf(v2, v3);
        v2 = result;
        v4 = new android.database.MatrixCursor();
        v5 = 1;
        v4 = /* new android.database.MatrixCursor(v1, v5); */ android.database.MatrixCursor.<init>(v4, v1, v5);
        android.database.MatrixCursor.addRow(v4, v2);
        return v4;
    }

    public void FileProvider(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = v13;
        v6 = v14;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "No external updates";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

}
