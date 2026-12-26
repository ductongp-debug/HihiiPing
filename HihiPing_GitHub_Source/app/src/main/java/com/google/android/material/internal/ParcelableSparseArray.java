package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/ParcelableSparseArray;
public class ParcelableSparseArray extends android.util.SparseArray implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    static {
        v0 = new com.google.android.material.internal.ParcelableSparseArray$1();
        v0 = /* new com.google.android.material.internal.ParcelableSparseArray$1(); */ com.google.android.material.internal.ParcelableSparseArray$1.<init>(v0);
        com.google.android.material.internal.ParcelableSparseArray.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    public void ParcelableSparseArray() {
        v0 = this;
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        return;
    }

    public void ParcelableSparseArray(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v6 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v6);
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v7);
        v0 = result;
        v1 = new int[v0];
        android.os.Parcel.readIntArray(v7, v1);
        // virtual: android.os.Parcel.readParcelableArray -> android.os.Parcelable[]
        result = android.os.Parcel.readParcelableArray(v7, v8);
        v2 = result;
        v3 = 0;
        if (v3 >= v0) goto L_0048;
        v4 = v0[v1];
        v5 = v0[v2];
        com.google.android.material.internal.ParcelableSparseArray.put(v6, v4, v5);
        v3 = v3 + 1;
        goto L_002e;
        return;
    }

    public void method_41159() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_41164() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        // virtual: com.google.android.material.internal.ParcelableSparseArray.size -> int
        result = com.google.android.material.internal.ParcelableSparseArray.size(v5);
        v0 = result;
        v1 = new int[v0];
        v2 = new android.os.Parcelable[v0];
        v3 = 0;
        if (v3 >= v0) goto L_0046;
        // virtual: com.google.android.material.internal.ParcelableSparseArray.keyAt -> int
        result = com.google.android.material.internal.ParcelableSparseArray.keyAt(v5, v3);
        v4 = result;
        v0[v1] = v4;
        // virtual: com.google.android.material.internal.ParcelableSparseArray.valueAt -> java.lang.Object
        result = com.google.android.material.internal.ParcelableSparseArray.valueAt(v5, v3);
        v4 = result;
        v4 = (android.os.Parcelable) v0;
        v0[v2] = v4;
        v3 = v3 + 1;
        goto L_001e;
        android.os.Parcel.writeInt(v6, v0);
        android.os.Parcel.writeIntArray(v6, v1);
        android.os.Parcel.writeParcelableArray(v6, v2, v7);
        return;
    }

}
