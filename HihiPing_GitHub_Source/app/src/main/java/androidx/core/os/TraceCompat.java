package androidx.core.os;

// Decompiled from: Landroidx/core/os/TraceCompat;
public final class TraceCompat {


    private void TraceCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void beginSection(java.lang.String p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0016;
        android.os.Trace.beginSection(v2);
        return;
    }

    public static void endSection() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0012;
        android.os.Trace.endSection();
        return;
    }

}
