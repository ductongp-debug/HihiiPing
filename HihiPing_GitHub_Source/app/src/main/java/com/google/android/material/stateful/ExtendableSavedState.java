package com.google.android.material.stateful;

// Decompiled from: Lcom/google/android/material/stateful/ExtendableSavedState;
public class ExtendableSavedState extends androidx.customview.view.AbsSavedState {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
    public final androidx.collection.SimpleArrayMap extendableStates;

    static {
        v0 = new com.google.android.material.stateful.ExtendableSavedState$1();
        v0 = /* new com.google.android.material.stateful.ExtendableSavedState$1(); */ com.google.android.material.stateful.ExtendableSavedState$1.<init>(v0);
        com.google.android.material.stateful.ExtendableSavedState.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    private void ExtendableSavedState(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v7 = /* new androidx.customview.view.AbsSavedState(v8, v9); */ androidx.customview.view.AbsSavedState.<init>(v7, v8, v9);
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v8);
        v0 = result;
        v1 = new java.lang.String[v0];
        android.os.Parcel.readStringArray(v8, v1);
        v2 = new android.os.Bundle[v0];
        v3 = android.os.Bundle.CREATOR; // static android.os.Parcelable$Creator
        android.os.Parcel.readTypedArray(v8, v2, v3);
        v3 = new androidx.collection.SimpleArrayMap();
        v3 = /* new androidx.collection.SimpleArrayMap(v0); */ androidx.collection.SimpleArrayMap.<init>(v3, v0);
        v7.extendableStates = v3; // androidx.collection.SimpleArrayMap
        v3 = 0;
        if (v3 >= v0) goto L_0060;
        v4 = v7.extendableStates; // androidx.collection.SimpleArrayMap
        v5 = v0[v1];
        v6 = v0[v2];
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v4, v5, v6);
        v3 = v3 + 1;
        goto L_0042;
        return;
    }

     void ExtendableSavedState(android.os.Parcel p0, java.lang.ClassLoader p1, com.google.android.material.stateful.ExtendableSavedState$1 p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new com.google.android.material.stateful.ExtendableSavedState(v1, v2); */ com.google.android.material.stateful.ExtendableSavedState.<init>(v0, v1, v2);
        return;
    }

    public void ExtendableSavedState(android.os.Parcelable p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.customview.view.AbsSavedState(v2); */ androidx.customview.view.AbsSavedState.<init>(v1, v2);
        v0 = new androidx.collection.SimpleArrayMap();
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        v1.extendableStates = v0; // androidx.collection.SimpleArrayMap
        return;
    }

    public void method_42152() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "ExtendableSavedState{";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v2);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " states=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.extendableStates; // androidx.collection.SimpleArrayMap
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

    public void method_42153() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        androidx.customview.view.AbsSavedState.writeToParcel(v5, v6, v7);
        v0 = v5.extendableStates; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v0);
        v0 = result;
        android.os.Parcel.writeInt(v6, v0);
        v1 = new java.lang.String[v0];
        v2 = new android.os.Bundle[v0];
        v3 = 0;
        if (v3 >= v0) goto L_0062;
        v4 = v5.extendableStates; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.keyAt(v4, v3);
        v4 = result;
        v4 = (java.lang.String) v0;
        v0[v1] = v4;
        v4 = v5.extendableStates; // androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v4, v3);
        v4 = result;
        v4 = (android.os.Bundle) v0;
        v0[v2] = v4;
        v3 = v3 + 1;
        goto L_002e;
        android.os.Parcel.writeStringArray(v6, v1);
        v3 = 0;
        android.os.Parcel.writeTypedArray(v6, v2, v3);
        return;
    }

}
