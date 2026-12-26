package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/Pair;
public final class Pair {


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

    public void method_46117() {
        v5 = this;
        v6 = v11;
        v0 = 1;
        if (v5 != v6) goto L_0010;
        return v0;
        v1 = (v6 instanceof com.hihidev.dev.Pair) ? 1 : 0;
        v2 = 0;
        if (v1 != null) goto L_001c;
        return v2;
        v1 = v6;
        v1 = (com.hihidev.dev.Pair) v0;
        v3 = v5.first; // java.lang.Object
        v4 = v1.first; // java.lang.Object
        // static: java.util.Objects.equals -> boolean
        result = java.util.Objects.equals(v3, v4);
        v3 = result;
        if (v3 == null) goto L_004e;
        v3 = v5.second; // java.lang.Object
        v4 = v1.second; // java.lang.Object
        // static: java.util.Objects.equals -> boolean
        result = java.util.Objects.equals(v3, v4);
        v3 = result;
        if (v3 == null) goto L_004e;
        goto L_0050;
        v0 = 0;
        return v0;
    }

    public void method_46118() {
        v3 = this;
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1 = v3.first; // java.lang.Object
        v2 = 0;
        v0[v0] = v1;
        v1 = v3.second; // java.lang.Object
        v2 = 1;
        v0[v0] = v1;
        // static: java.util.Objects.hash -> int
        result = java.util.Objects.hash(v0);
        v0 = result;
        return v0;
    }

}
