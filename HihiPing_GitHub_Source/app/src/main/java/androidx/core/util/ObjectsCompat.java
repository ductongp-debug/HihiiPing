package androidx.core.util;

// Decompiled from: Landroidx/core/util/ObjectsCompat;
public class ObjectsCompat {


    private void ObjectsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean equals(java.lang.Object p0, java.lang.Object p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        // static: java.util.Objects.equals -> boolean
        result = java.util.Objects.equals(v2, v3);
        v0 = result;
        return v0;
        if (v2 == v3) goto L_0038;
        if (v2 == null) goto L_0034;
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v2, v3);
        v0 = result;
        if (v0 == null) goto L_0034;
        goto L_0038;
        v0 = 0;
        goto L_003a;
        v0 = 1;
        return v0;
    }

    public static int hash(java.lang.Object[] p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // static: java.util.Objects.hash -> int
        result = java.util.Objects.hash(v2);
        v0 = result;
        return v0;
        // static: java.util.Arrays.hashCode -> int
        result = java.util.Arrays.hashCode(v2);
        v0 = result;
        return v0;
    }

    public static int hashCode(java.lang.Object p0) {
        v1 = p0;
        if (v1 == null) goto L_0012;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v1);
        v0 = result;
        goto L_0014;
        v0 = 0;
        return v0;
    }

}
