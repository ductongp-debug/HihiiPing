package androidx.core.util;

// Decompiled from: Landroidx/core/util/LogWriter;
public class LogWriter extends java.io.Writer {


    // --- Instance Fields ---
    private java.lang.StringBuilder mBuilder;
    private final java.lang.String mTag;

    public void LogWriter(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.io.Writer(); */ java.io.Writer.<init>(v2);
        v0 = new java.lang.StringBuilder();
        v1 = 128;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v2.mBuilder = v0; // java.lang.StringBuilder
        v2.mTag = v3; // java.lang.String
        return;
    }

    private void flushBuilder() {
        v3 = this;
        v0 = v3.mBuilder; // java.lang.StringBuilder
        // virtual: java.lang.StringBuilder.length -> int
        result = java.lang.StringBuilder.length(v0);
        v0 = result;
        if (v0 <= 0) goto L_003e;
        v0 = v3.mTag; // java.lang.String
        v1 = v3.mBuilder; // java.lang.StringBuilder
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v1);
        v0 = v3.mBuilder; // java.lang.StringBuilder
        v1 = 0;
        // virtual: java.lang.StringBuilder.length -> int
        result = java.lang.StringBuilder.length(v0);
        v2 = result;
        // virtual: java.lang.StringBuilder.delete -> java.lang.StringBuilder
        result = java.lang.StringBuilder.delete(v0, v1, v2);
        return;
    }

    public int access$1300(com.hihidev.dev.FloatingService p0) {
        v0 = this;
        androidx.core.util.LogWriter.flushBuilder(v0);
        return;
    }

    public int access$1400(com.hihidev.dev.FloatingService p0) {
        v0 = this;
        androidx.core.util.LogWriter.flushBuilder(v0);
        return;
    }

    public android.widget.TextView access$1600(com.hihidev.dev.FloatingService p0) {
        v3 = this;
        v4 = p0;
        v5 = v12;
        v6 = v13;
        v0 = 0;
        if (v0 >= v6) goto L_003e;
        v1 = v5 + v0;
        v1 = v0[v4];
        v2 = 10;
        if (v1 != v2) goto L_002e;
        androidx.core.util.LogWriter.flushBuilder(v3);
        goto L_0038;
        v2 = v3.mBuilder; // java.lang.StringBuilder
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        v0 = v0 + 1;
        goto L_0012;
        return;
    }

}
