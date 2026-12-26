package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/ProcNet;
public final class ProcNet {

    // --- Static Fields ---
    private static java.lang.String LISTEN;

    static {
        v0 = "0A";
        com.hihidev.dev.ProcNet.LISTEN = v0; // static java.lang.String
        return;
    }

    private void ProcNet() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.util.List listeningPorts(java.lang.String p0) {
        v9 = p0;
        v0 = new java.util.LinkedHashSet();
        v0 = /* new java.util.LinkedHashSet(); */ java.util.LinkedHashSet.<init>(v0);
        if (v9 != null) goto L_001e;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(v0); */ java.util.ArrayList.<init>(v1, v0);
        return v1;
        v1 = "\n";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v9, v1);
        v1 = result;
        v2 = v1.length;
        v3 = 0;
        if (v3 >= v2) goto L_00cc;
        v4 = v0[v1];
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v4);
        v5 = result;
        v6 = "\\s+";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v5, v6);
        v5 = result;
        v6 = v5.length;
        v7 = 4;
        if (v6 < v7) goto L_00c4;
        v6 = 3;
        v6 = v0[v5];
        v7 = "0A";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v6);
        v6 = result;
        if (v6 == null) goto L_00c4;
        v6 = 1;
        v7 = v0[v5];
        v8 = 58;
        // virtual: java.lang.String.lastIndexOf -> int
        result = java.lang.String.lastIndexOf(v7, v8);
        v7 = result;
        v8 = v7;
        if (v7 < 0) goto L_00c4;
        v6 = v0[v5];
        v7 = v8 + 1;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v6, v7);
        v6 = result;
        v7 = 16;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v6, v7);
        v6 = result;
        if (v6 <= 0) goto L_00be;
        v7 = 65535;
        if (v6 > v7) goto L_00be;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v7 = result;
        // virtual: java.util.LinkedHashSet.add -> boolean
        result = java.util.LinkedHashSet.add(v0, v7);
        goto L_00c4;
        v6 = exception;
        v3 = v3 + 1;
        goto L_0030;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(v0); */ java.util.ArrayList.<init>(v1, v0);
        return v1;
    }

}
