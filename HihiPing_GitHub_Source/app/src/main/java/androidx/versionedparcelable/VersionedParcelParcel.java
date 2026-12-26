package androidx.versionedparcelable;

// Decompiled from: Landroidx/versionedparcelable/VersionedParcelParcel;
 class VersionedParcelParcel extends androidx.versionedparcelable.VersionedParcel {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private int mCurrentField;
    private final int mEnd;
    private int mNextRead;
    private final int mOffset;
    private final android.os.Parcel mParcel;
    private final android.util.SparseIntArray mPositionLookup;
    private final java.lang.String mPrefix;

    static {
        v0 = "VersionedParcelParcel";
        androidx.versionedparcelable.VersionedParcelParcel.TAG = v0; // static java.lang.String
        return;
    }

     void VersionedParcelParcel(android.os.Parcel p0) {
        v3 = this;
        v4 = p0;
        // virtual: android.os.Parcel.dataPosition -> int
        result = android.os.Parcel.dataPosition(v4);
        v0 = result;
        // virtual: android.os.Parcel.dataSize -> int
        result = android.os.Parcel.dataSize(v4);
        v1 = result;
        v2 = "";
        v3 = /* new androidx.versionedparcelable.VersionedParcelParcel(v4, v0, v1, v2); */ androidx.versionedparcelable.VersionedParcelParcel.<init>(v3, v4, v0, v1, v2);
        return;
    }

     void VersionedParcelParcel(android.os.Parcel p0, int p1, int p2, java.lang.String p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new androidx.versionedparcelable.VersionedParcel(); */ androidx.versionedparcelable.VersionedParcel.<init>(v1);
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v1.mPositionLookup = v0; // android.util.SparseIntArray
        v0 = -1;
        v1.mCurrentField = v0; // int
        v0 = 0;
        v1.mNextRead = v0; // int
        v1.mParcel = v2; // android.os.Parcel
        v1.mOffset = v3; // int
        v1.mEnd = v4; // int
        v1.mNextRead = v3; // int
        v1.mPrefix = v5; // java.lang.String
        return;
    }

    private int readUntilField(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mNextRead; // int
        v1 = v3.mEnd; // int
        if (v0 >= v1) goto L_0054;
        v1 = v3.mParcel; // android.os.Parcel
        android.os.Parcel.setDataPosition(v1, v0);
        v0 = v3.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v0);
        v0 = result;
        v1 = v3.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v1);
        v1 = result;
        v2 = v3.mNextRead; // int
        v2 += v0;
        v3.mNextRead = v2; // int
        if (v1 != v4) goto L_0052;
        v2 = v3.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.dataPosition -> int
        result = android.os.Parcel.dataPosition(v2);
        v2 = result;
        return v2;
        goto L_0008;
        v0 = -1;
        return v0;
    }

    public void method_36161() {
        v4 = this;
        v0 = v4.mCurrentField; // int
        if (v0 < 0) goto L_0046;
        v1 = v4.mPositionLookup; // android.util.SparseIntArray
        // virtual: android.util.SparseIntArray.get -> int
        result = android.util.SparseIntArray.get(v1, v0);
        v0 = result;
        v1 = v4.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.dataPosition -> int
        result = android.os.Parcel.dataPosition(v1);
        v1 = result;
        v2 = v1 - v0;
        v3 = v4.mParcel; // android.os.Parcel
        android.os.Parcel.setDataPosition(v3, v0);
        v3 = v4.mParcel; // android.os.Parcel
        android.os.Parcel.writeInt(v3, v2);
        v3 = v4.mParcel; // android.os.Parcel
        android.os.Parcel.setDataPosition(v3, v1);
        return;
    }

    protected void method_36162() {
        v6 = this;
        v0 = new androidx.versionedparcelable.VersionedParcelParcel();
        v1 = v6.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.dataPosition -> int
        result = android.os.Parcel.dataPosition(v1);
        v2 = result;
        v3 = v6.mNextRead; // int
        v4 = v6.mOffset; // int
        if (v3 != v4) goto L_0024;
        v3 = v6.mEnd; // int
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = v6.mPrefix; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = "  ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v0 = /* new androidx.versionedparcelable.VersionedParcelParcel(v1, v2, v3, v4); */ androidx.versionedparcelable.VersionedParcelParcel.<init>(v0, v1, v2, v3, v4);
        return v0;
    }

    public void method_36163() {
        v1 = this;
        v0 = v1.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v0);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_36164() {
        v2 = this;
        v0 = v2.mParcel; // android.os.Parcel
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v1 = result;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v1);
        v1 = result;
        // virtual: android.os.Parcel.readBundle -> android.os.Bundle
        result = android.os.Parcel.readBundle(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_36165() {
        v3 = this;
        v0 = v3.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v0);
        v0 = result;
        if (v0 >= 0) goto L_0018;
        v1 = 0;
        return v1;
        v1 = new byte[v0];
        v2 = v3.mParcel; // android.os.Parcel
        android.os.Parcel.readByteArray(v2, v1);
        return v1;
    }

    public void method_36166() {
        v2 = this;
        v0 = v2.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readDouble -> double
        result = android.os.Parcel.readDouble(v0);
        v0 = result;
        return v0;
    }

    public void method_36167() {
        v2 = this;
        v3 = v8;
        // direct: androidx.versionedparcelable.VersionedParcelParcel.readUntilField -> int
        result = androidx.versionedparcelable.VersionedParcelParcel.readUntilField(v2, v3);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_001a;
        v1 = 0;
        return v1;
        v1 = v2.mParcel; // android.os.Parcel
        android.os.Parcel.setDataPosition(v1, v0);
        v1 = 1;
        return v1;
    }

    public void method_36168() {
        v1 = this;
        v0 = v1.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readFloat -> float
        result = android.os.Parcel.readFloat(v0);
        v0 = result;
        return v0;
    }

    public void method_36169() {
        v1 = this;
        v0 = v1.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v0);
        v0 = result;
        return v0;
    }

    public void method_36170() {
        v2 = this;
        v0 = v2.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readLong -> long
        result = android.os.Parcel.readLong(v0);
        v0 = result;
        return v0;
    }

    public void method_36171() {
        v2 = this;
        v0 = v2.mParcel; // android.os.Parcel
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v1 = result;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v1);
        v1 = result;
        // virtual: android.os.Parcel.readParcelable -> android.os.Parcelable
        result = android.os.Parcel.readParcelable(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_36172() {
        v1 = this;
        v0 = v1.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v0);
        v0 = result;
        return v0;
    }

    public void method_36173() {
        v1 = this;
        v0 = v1.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.readStrongBinder -> android.os.IBinder
        result = android.os.Parcel.readStrongBinder(v0);
        v0 = result;
        return v0;
    }

    public void method_36176() {
        v2 = this;
        v3 = v8;
        androidx.versionedparcelable.VersionedParcelParcel.closeField(v2);
        v2.mCurrentField = v3; // int
        v0 = v2.mPositionLookup; // android.util.SparseIntArray
        v1 = v2.mParcel; // android.os.Parcel
        // virtual: android.os.Parcel.dataPosition -> int
        result = android.os.Parcel.dataPosition(v1);
        v1 = result;
        android.util.SparseIntArray.put(v0, v3, v1);
        v0 = 0;
        androidx.versionedparcelable.VersionedParcelParcel.writeInt(v2, v0);
        androidx.versionedparcelable.VersionedParcelParcel.writeInt(v2, v3);
        return;
    }

    public void method_36177() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeInt(v0, v2);
        return;
    }

    public void method_36178() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeBundle(v0, v2);
        return;
    }

    public void method_36179() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0024;
        v0 = v2.mParcel; // android.os.Parcel
        v1 = v3.length;
        android.os.Parcel.writeInt(v0, v1);
        v0 = v2.mParcel; // android.os.Parcel
        android.os.Parcel.writeByteArray(v0, v3);
        goto L_0030;
        v0 = v2.mParcel; // android.os.Parcel
        v1 = -1;
        android.os.Parcel.writeInt(v0, v1);
        return;
    }

    public void method_36180() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        if (v3 == null) goto L_002c;
        v0 = v2.mParcel; // android.os.Parcel
        v1 = v3.length;
        android.os.Parcel.writeInt(v0, v1);
        v0 = v2.mParcel; // android.os.Parcel
        android.os.Parcel.writeByteArray(v0, v3, v4, v5);
        goto L_0038;
        v0 = v2.mParcel; // android.os.Parcel
        v1 = -1;
        android.os.Parcel.writeInt(v0, v1);
        return;
    }

    public void method_36181() {
        v1 = this;
        v2 = v0;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeDouble(v0, v2, v3);
        return;
    }

    public void method_36182() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeFloat(v0, v2);
        return;
    }

    public void method_36183() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeInt(v0, v2);
        return;
    }

    public void method_36184() {
        v1 = this;
        v2 = v0;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeLong(v0, v2, v3);
        return;
    }

    public void method_36185() {
        v2 = this;
        v3 = v8;
        v0 = v2.mParcel; // android.os.Parcel
        v1 = 0;
        android.os.Parcel.writeParcelable(v0, v3, v1);
        return;
    }

    public void method_36186() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeString(v0, v2);
        return;
    }

    public void method_36187() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeStrongBinder(v0, v2);
        return;
    }

    public void method_36188() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParcel; // android.os.Parcel
        android.os.Parcel.writeStrongInterface(v0, v2);
        return;
    }

}
