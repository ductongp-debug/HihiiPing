package androidx.core.os;

// Decompiled from: Landroidx/core/os/BuildCompat;
public class BuildCompat {


    private void BuildCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean isAtLeastN() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public static boolean isAtLeastNMR1() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 25;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public static boolean isAtLeastO() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public static boolean isAtLeastOMR1() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 27;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public static boolean isAtLeastP() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public static boolean isAtLeastQ() {
        v0 = android.os.Build$VERSION.CODENAME; // static java.lang.String
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v0);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 != v1) goto L_003e;
        v0 = android.os.Build$VERSION.CODENAME; // static java.lang.String
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v0, v2);
        v0 = result;
        v3 = 81;
        if (v0 < v3) goto L_003e;
        v0 = android.os.Build$VERSION.CODENAME; // static java.lang.String
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v0, v2);
        v0 = result;
        v3 = 90;
        if (v0 > v3) goto L_003e;
        goto L_0040;
        v1 = 0;
        return v1;
    }

}
