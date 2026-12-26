package androidx.transition;

// Decompiled from: Landroidx/transition/TransitionValues;
public class TransitionValues {


    // --- Instance Fields ---
    final java.util.ArrayList mTargetedTransitions;
    public final java.util.Map values;
    public android.view.View view;

    public void TransitionValues() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v1.values = v0; // java.util.Map
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTargetedTransitions = v0; // java.util.ArrayList
        return;
    }

    public void method_34837() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.transition.TransitionValues) ? 1 : 0;
        if (v0 == null) goto L_0040;
        v0 = v2.view; // android.view.View
        v1 = v3;
        v1 = (androidx.transition.TransitionValues) v0;
        v1 = v1.view; // android.view.View
        if (v0 != v1) goto L_0040;
        v0 = v2.values; // java.util.Map
        v1 = v3;
        v1 = (androidx.transition.TransitionValues) v0;
        v1 = v1.values; // java.util.Map
        // interface: java.util.Map.equals -> boolean
        result = java.util.Map.equals(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0040;
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_34838() {
        v2 = this;
        v0 = v2.view; // android.view.View
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        v0 = v0 * 31;
        v1 = v2.values; // java.util.Map
        // interface: java.util.Map.hashCode -> int
        result = java.util.Map.hashCode(v1);
        v1 = result;
        v0 += v1;
        return v0;
    }

    public void method_34839() {
        v6 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "TransitionValues@";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: androidx.transition.TransitionValues.hashCode -> int
        result = androidx.transition.TransitionValues.hashCode(v6);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ":\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v2 = "    view = ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v6.view; // android.view.View
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v3 = "    values:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v1 = v6.values; // java.util.Map
        // interface: java.util.Map.keySet -> java.util.Set
        result = java.util.Map.keySet(v1);
        v1 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v3 = result;
        if (v3 == null) goto L_011e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v3 = result;
        v3 = (java.lang.String) v0;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v5 = "    ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v3);
        v5 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v6.values; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v5, v3);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        goto L_00b6;
        return v0;
    }

}
