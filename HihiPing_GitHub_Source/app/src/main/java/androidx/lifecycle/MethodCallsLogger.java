package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/MethodCallsLogger;
public class MethodCallsLogger {


    // --- Instance Fields ---
    private java.util.Map mCalledMethods;

    public void MethodCallsLogger() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v1.mCalledMethods = v0; // java.util.Map
        return;
    }

    public void method_27797() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        v0 = v7.mCalledMethods; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v8);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        v1 = 0;
        if (v0 == null) goto L_002c;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v2 = result;
        goto L_002e;
        v2 = 0;
        v3 = v2 & v9;
        v4 = 1;
        if (v3 == null) goto L_003c;
        v3 = 1;
        goto L_003e;
        v3 = 0;
        v5 = v7.mCalledMethods; // java.util.Map
        v6 = v2 | v9;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v6 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v5, v8, v6);
        if (v3 != null) goto L_005a;
        v1 = 1;
        return v1;
    }

}
