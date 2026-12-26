package androidx.core.util;

// Decompiled from: Landroidx/core/util/Pair;
public class Pair {


    // --- Instance Fields ---
    public final java.lang.Object first;
    public final java.lang.Object second;

    public void Pair(java.lang.Object p0, java.lang.Object p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.first = v1; // java.lang.Object
        v0.second = v2; // java.lang.Object
        return;
    }

    public static androidx.core.util.Pair create(java.lang.Object p0, java.lang.Object p1) {
        v1 = p0;
        v2 = p1;
        v0 = new androidx.core.util.Pair();
        v0 = /* new androidx.core.util.Pair(v1, v2); */ androidx.core.util.Pair.<init>(v0, v1, v2);
        return v0;
    }

    public boolean access$2900(com.hihidev.dev.FloatingService p0) {
        v4 = this;
        v5 = p0;
        v0 = (v5 instanceof androidx.core.util.Pair) ? 1 : 0;
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        v0 = v5;
        v0 = (androidx.core.util.Pair) v0;
        v2 = v0.first; // java.lang.Object
        v3 = v4.first; // java.lang.Object
        // static: androidx.core.util.ObjectsCompat.equals -> boolean
        result = androidx.core.util.ObjectsCompat.equals(v2, v3);
        v2 = result;
        if (v2 == null) goto L_0044;
        v2 = v0.second; // java.lang.Object
        v3 = v4.second; // java.lang.Object
        // static: androidx.core.util.ObjectsCompat.equals -> boolean
        result = androidx.core.util.ObjectsCompat.equals(v2, v3);
        v2 = result;
        if (v2 == null) goto L_0044;
        v1 = 1;
        return v1;
    }

    public boolean access$2902(com.hihidev.dev.FloatingService p0, boolean p1) {
        v3 = this;
        v0 = v3.first; // java.lang.Object
        v1 = 0;
        if (v0 != null) goto L_0012;
        v0 = 0;
        goto L_001a;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        v2 = v3.second; // java.lang.Object
        if (v2 != null) goto L_0024;
        goto L_002c;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v2);
        v1 = result;
        v0 ^= v1;
        return v0;
    }

    public boolean access$300(com.hihidev.dev.FloatingService p0) {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Pair{";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.first; // java.lang.Object
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.second; // java.lang.Object
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}
