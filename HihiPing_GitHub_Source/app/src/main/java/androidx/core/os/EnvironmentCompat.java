package androidx.core.os;

// Decompiled from: Landroidx/core/os/EnvironmentCompat;
public final class EnvironmentCompat {

    // --- Static Fields ---
    public static java.lang.String MEDIA_UNKNOWN;
    private static java.lang.String TAG;

    static {
        v0 = "unknown";
        androidx.core.os.EnvironmentCompat.MEDIA_UNKNOWN = v0; // static java.lang.String
        v0 = "EnvironmentCompat";
        androidx.core.os.EnvironmentCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void EnvironmentCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.lang.String getStorageState(java.io.File p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // static: android.os.Environment.getStorageState -> java.lang.String
        result = android.os.Environment.getStorageState(v3);
        v0 = result;
        return v0;
        // virtual: java.io.File.getCanonicalPath -> java.lang.String
        result = java.io.File.getCanonicalPath(v3);
        v0 = result;
        // static: android.os.Environment.getExternalStorageDirectory -> java.io.File
        result = android.os.Environment.getExternalStorageDirectory();
        v1 = result;
        // virtual: java.io.File.getCanonicalPath -> java.lang.String
        result = java.io.File.getCanonicalPath(v1);
        v1 = result;
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v0, v1);
        v2 = result;
        if (v2 == null) goto L_0048;
        // static: android.os.Environment.getExternalStorageState -> java.lang.String
        result = android.os.Environment.getExternalStorageState();
        v2 = result;
        return v2;
        goto L_007c;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Failed to resolve canonical path: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "EnvironmentCompat";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v1);
        v0 = "unknown";
        return v0;
    }

}
