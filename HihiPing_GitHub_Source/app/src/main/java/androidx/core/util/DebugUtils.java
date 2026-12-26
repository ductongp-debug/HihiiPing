package androidx.core.util;

// Decompiled from: Landroidx/core/util/DebugUtils;
public class DebugUtils {


    private void DebugUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void buildShortClassTag(java.lang.Object p0, java.lang.StringBuilder p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_001a;
        v0 = "null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        goto L_008c;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v0 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v0);
        v0 = result;
        if (v0 == null) goto L_003a;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v0);
        v1 = result;
        if (v1 > 0) goto L_0066;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v1 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v1);
        v0 = result;
        v1 = 46;
        // virtual: java.lang.String.lastIndexOf -> int
        result = java.lang.String.lastIndexOf(v0, v1);
        v1 = result;
        if (v1 <= 0) goto L_0066;
        v2 = v1 + 1;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v0, v2);
        v0 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v1 = 123;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v3);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v1);
        return;
    }

}
