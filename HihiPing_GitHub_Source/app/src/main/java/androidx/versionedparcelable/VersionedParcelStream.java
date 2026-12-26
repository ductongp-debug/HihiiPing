package androidx.versionedparcelable;

// Decompiled from: Landroidx/versionedparcelable/VersionedParcelStream;
 class VersionedParcelStream extends androidx.versionedparcelable.VersionedParcel {

    // --- Static Fields ---
    private static final int TYPE_BOOLEAN;
    private static final int TYPE_BOOLEAN_ARRAY;
    private static final int TYPE_DOUBLE;
    private static final int TYPE_DOUBLE_ARRAY;
    private static final int TYPE_FLOAT;
    private static final int TYPE_FLOAT_ARRAY;
    private static final int TYPE_INT;
    private static final int TYPE_INT_ARRAY;
    private static final int TYPE_LONG;
    private static final int TYPE_LONG_ARRAY;
    private static final int TYPE_NULL;
    private static final int TYPE_STRING;
    private static final int TYPE_STRING_ARRAY;
    private static final int TYPE_SUB_BUNDLE;
    private static final int TYPE_SUB_PERSISTABLE_BUNDLE;
    private static final java.nio.charset.Charset UTF_16;

    // --- Instance Fields ---
    private final android.util.SparseArray mCachedFields;
    private java.io.DataInputStream mCurrentInput;
    private java.io.DataOutputStream mCurrentOutput;
    private androidx.versionedparcelable.VersionedParcelStream$FieldBuffer mFieldBuffer;
    private boolean mIgnoreParcelables;
    private final java.io.DataInputStream mMasterInput;
    private final java.io.DataOutputStream mMasterOutput;

    static {
        v0 = "UTF-16";
        // static: java.nio.charset.Charset.forName -> java.nio.charset.Charset
        result = java.nio.charset.Charset.forName(v0);
        v0 = result;
        androidx.versionedparcelable.VersionedParcelStream.UTF_16 = v0; // static java.nio.charset.Charset
        return;
    }

    public void VersionedParcelStream(java.io.InputStream p0, java.io.OutputStream p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new androidx.versionedparcelable.VersionedParcel(); */ androidx.versionedparcelable.VersionedParcel.<init>(v2);
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        v2.mCachedFields = v0; // android.util.SparseArray
        v0 = 0;
        if (v3 == null) goto L_0032;
        v1 = new java.io.DataInputStream();
        v1 = /* new java.io.DataInputStream(v3); */ java.io.DataInputStream.<init>(v1, v3);
        goto L_0034;
        v1 = v0;
        v2.mMasterInput = v1; // java.io.DataInputStream
        if (v4 == null) goto L_0046;
        v0 = new java.io.DataOutputStream();
        v0 = /* new java.io.DataOutputStream(v4); */ java.io.DataOutputStream.<init>(v0, v4);
        v2.mMasterOutput = v0; // java.io.DataOutputStream
        v2.mCurrentInput = v1; // java.io.DataInputStream
        v2.mCurrentOutput = v0; // java.io.DataOutputStream
        return;
    }

    private void readObject(int p0, java.lang.String p1, android.os.Bundle p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        switch (v4) { /* packed/sparse-switch */ }
        v0 = new java.lang.RuntimeException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unknown type ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readFloatArray -> float[]
        result = androidx.versionedparcelable.VersionedParcelStream.readFloatArray(v3);
        v0 = result;
        android.os.Bundle.putFloatArray(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readFloat -> float
        result = androidx.versionedparcelable.VersionedParcelStream.readFloat(v3);
        v0 = result;
        android.os.Bundle.putFloat(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readLongArray -> long[]
        result = androidx.versionedparcelable.VersionedParcelStream.readLongArray(v3);
        v0 = result;
        android.os.Bundle.putLongArray(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readLong -> long
        result = androidx.versionedparcelable.VersionedParcelStream.readLong(v3);
        v0 = result;
        android.os.Bundle.putLong(v6, v5, v0, v1);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readIntArray -> int[]
        result = androidx.versionedparcelable.VersionedParcelStream.readIntArray(v3);
        v0 = result;
        android.os.Bundle.putIntArray(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readInt -> int
        result = androidx.versionedparcelable.VersionedParcelStream.readInt(v3);
        v0 = result;
        android.os.Bundle.putInt(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readDoubleArray -> double[]
        result = androidx.versionedparcelable.VersionedParcelStream.readDoubleArray(v3);
        v0 = result;
        android.os.Bundle.putDoubleArray(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readDouble -> double
        result = androidx.versionedparcelable.VersionedParcelStream.readDouble(v3);
        v0 = result;
        android.os.Bundle.putDouble(v6, v5, v0, v1);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readBooleanArray -> boolean[]
        result = androidx.versionedparcelable.VersionedParcelStream.readBooleanArray(v3);
        v0 = result;
        android.os.Bundle.putBooleanArray(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readBoolean -> boolean
        result = androidx.versionedparcelable.VersionedParcelStream.readBoolean(v3);
        v0 = result;
        android.os.Bundle.putBoolean(v6, v5, v0);
        goto L_013e;
        v0 = 0;
        v0 = new java.lang.String[v0];
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readArray -> java.lang.Object[]
        result = androidx.versionedparcelable.VersionedParcelStream.readArray(v3, v0);
        v0 = result;
        v0 = (java.lang.String[]) v0;
        android.os.Bundle.putStringArray(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcelStream.readString(v3);
        v0 = result;
        android.os.Bundle.putString(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readBundle -> android.os.Bundle
        result = androidx.versionedparcelable.VersionedParcelStream.readBundle(v3);
        v0 = result;
        android.os.Bundle.putBundle(v6, v5, v0);
        goto L_013e;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readBundle -> android.os.Bundle
        result = androidx.versionedparcelable.VersionedParcelStream.readBundle(v3);
        v0 = result;
        android.os.Bundle.putBundle(v6, v5, v0);
        goto L_013e;
        v0 = 0;
        android.os.Bundle.putParcelable(v6, v5, v0);
        return;
        return v0;
        v0 = v0 * v0;
        v0 = (int) v0;
        v0 = (float) v0;
        // op_0x7a
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0.availMem = v0; // long
        v0 = v0.availMem; // long
        v0[v0] = v0;
        v0 = v0[v0];
        if (v0 <= 0) goto L_0170;
        if (v0 >= v0) goto L_0174;
        v0 = cmpl-float(v0, v0);
        // filled-new-array byte()
    }

    private void writeObject(java.lang.Object p0) {
        v3 = this;
        v4 = p0;
        if (v4 != null) goto L_0018;
        v0 = 0;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof android.os.Bundle) ? 1 : 0;
        if (v0 == null) goto L_0038;
        v0 = 1;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (android.os.Bundle) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeBundle(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof java.lang.String) ? 1 : 0;
        if (v0 == null) goto L_0058;
        v0 = 3;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (java.lang.String) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeString(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof java.lang.String[]) ? 1 : 0;
        if (v0 == null) goto L_007c;
        v0 = 4;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (java.lang.String[]) v0;
        v0 = (java.lang.String[]) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeArray(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof java.lang.Boolean) ? 1 : 0;
        if (v0 == null) goto L_00a4;
        v0 = 5;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        androidx.versionedparcelable.VersionedParcelStream.writeBoolean(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof boolean[]) ? 1 : 0;
        if (v0 == null) goto L_00c8;
        v0 = 6;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (boolean[]) v0;
        v0 = (boolean[]) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeBooleanArray(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof java.lang.Double) ? 1 : 0;
        if (v0 == null) goto L_00f0;
        v0 = 7;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (java.lang.Double) v0;
        // virtual: java.lang.Double.doubleValue -> double
        result = java.lang.Double.doubleValue(v0);
        v0 = result;
        androidx.versionedparcelable.VersionedParcelStream.writeDouble(v3, v0, v1);
        goto L_01f8;
        v0 = (v4 instanceof double[]) ? 1 : 0;
        if (v0 == null) goto L_0116;
        v0 = 8;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (double[]) v0;
        v0 = (double[]) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeDoubleArray(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof java.lang.Integer) ? 1 : 0;
        if (v0 == null) goto L_013e;
        v0 = 9;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof int[]) ? 1 : 0;
        if (v0 == null) goto L_0162;
        v0 = 10;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (int[]) v0;
        v0 = (int[]) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeIntArray(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof java.lang.Long) ? 1 : 0;
        if (v0 == null) goto L_018a;
        v0 = 11;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (java.lang.Long) v0;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v0);
        v0 = result;
        androidx.versionedparcelable.VersionedParcelStream.writeLong(v3, v0, v1);
        goto L_01f8;
        v0 = (v4 instanceof long[]) ? 1 : 0;
        if (v0 == null) goto L_01ae;
        v0 = 12;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (long[]) v0;
        v0 = (long[]) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeLongArray(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof java.lang.Float) ? 1 : 0;
        if (v0 == null) goto L_01d6;
        v0 = 13;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v0);
        v0 = result;
        androidx.versionedparcelable.VersionedParcelStream.writeFloat(v3, v0);
        goto L_01f8;
        v0 = (v4 instanceof float[]) ? 1 : 0;
        if (v0 == null) goto L_01fa;
        v0 = 14;
        androidx.versionedparcelable.VersionedParcelStream.writeInt(v3, v0);
        v0 = v4;
        v0 = (float[]) v0;
        v0 = (float[]) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeFloatArray(v3, v0);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unsupported type ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_36254() {
        v2 = this;
        v0 = v2.mFieldBuffer; // androidx.versionedparcelable.VersionedParcelStream$FieldBuffer
        if (v0 == null) goto L_003e;
        v0 = v0.mOutput; // java.io.ByteArrayOutputStream
        // virtual: java.io.ByteArrayOutputStream.size -> int
        result = java.io.ByteArrayOutputStream.size(v0);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = v2.mFieldBuffer; // androidx.versionedparcelable.VersionedParcelStream$FieldBuffer
        androidx.versionedparcelable.VersionedParcelStream$FieldBuffer.flushField(v0);
        v0 = 0;
        v2.mFieldBuffer = v0; // androidx.versionedparcelable.VersionedParcelStream$FieldBuffer
        goto L_003e;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
        return;
    }

    protected void method_36255() {
        v3 = this;
        v0 = new androidx.versionedparcelable.VersionedParcelStream();
        v1 = v3.mCurrentInput; // java.io.DataInputStream
        v2 = v3.mCurrentOutput; // java.io.DataOutputStream
        v0 = /* new androidx.versionedparcelable.VersionedParcelStream(v1, v2); */ androidx.versionedparcelable.VersionedParcelStream.<init>(v0, v1, v2);
        return v0;
    }

    public void method_36256() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void method_36258() {
        v2 = this;
        v0 = v2.mCurrentInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readBoolean -> boolean
        result = java.io.DataInputStream.readBoolean(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36260() {
        v5 = this;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readInt -> int
        result = androidx.versionedparcelable.VersionedParcelStream.readInt(v5);
        v0 = result;
        if (v0 >= 0) goto L_0014;
        v1 = 0;
        return v1;
        v1 = new android.os.Bundle();
        v1 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v1);
        v2 = 0;
        if (v2 >= v0) goto L_0040;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcelStream.readString(v5);
        v3 = result;
        // virtual: androidx.versionedparcelable.VersionedParcelStream.readInt -> int
        result = androidx.versionedparcelable.VersionedParcelStream.readInt(v5);
        v4 = result;
        androidx.versionedparcelable.VersionedParcelStream.readObject(v5, v4, v3, v1);
        v2 = v2 + 1;
        goto L_0020;
        return v1;
    }

    public void method_36261() {
        v3 = this;
        v0 = v3.mCurrentInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readInt -> int
        result = java.io.DataInputStream.readInt(v0);
        v0 = result;
        if (v0 <= 0) goto L_0024;
        v1 = new byte[v0];
        v2 = v3.mCurrentInput; // java.io.DataInputStream
        java.io.DataInputStream.readFully(v2, v1);
        return v1;
        v1 = 0;
        return v1;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36262() {
        v2 = this;
        v0 = v2.mCurrentInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readDouble -> double
        result = java.io.DataInputStream.readDouble(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36264() {
        v7 = this;
        v8 = v13;
        v0 = v7.mCachedFields; // android.util.SparseArray
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v0, v8);
        v0 = result;
        v0 = (androidx.versionedparcelable.VersionedParcelStream$InputBuffer) v0;
        v1 = 1;
        if (v0 == null) goto L_0032;
        v2 = v7.mCachedFields; // android.util.SparseArray
        android.util.SparseArray.remove(v2, v8);
        v2 = v0.mInputStream; // java.io.DataInputStream
        v7.mCurrentInput = v2; // java.io.DataInputStream
        return v1;
        v2 = v7.mMasterInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readInt -> int
        result = java.io.DataInputStream.readInt(v2);
        v2 = result;
        v3 = 65535;
        v4 = v2 & v3;
        if (v4 != v3) goto L_005a;
        v5 = v7.mMasterInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readInt -> int
        result = java.io.DataInputStream.readInt(v5);
        v5 = result;
        v4 = v5;
        v5 = new androidx.versionedparcelable.VersionedParcelStream$InputBuffer();
        v6 = v2 >> 16;
        v3 &= v6;
        v6 = v7.mMasterInput; // java.io.DataInputStream
        v5 = /* new androidx.versionedparcelable.VersionedParcelStream$InputBuffer(v3, v4, v6); */ androidx.versionedparcelable.VersionedParcelStream$InputBuffer.<init>(v5, v3, v4, v6);
        v0 = v5;
        v3 = v0.mFieldId; // int
        if (v3 != v8) goto L_0082;
        v3 = v0.mInputStream; // java.io.DataInputStream
        v7.mCurrentInput = v3; // java.io.DataInputStream
        return v1;
        v3 = v7.mCachedFields; // android.util.SparseArray
        v5 = v0.mFieldId; // int
        android.util.SparseArray.put(v3, v5, v0);
        goto L_0032;
        v1 = exception;
        v1 = 0;
        return v1;
    }

    public void method_36265() {
        v2 = this;
        v0 = v2.mCurrentInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readFloat -> float
        result = java.io.DataInputStream.readFloat(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36267() {
        v2 = this;
        v0 = v2.mCurrentInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readInt -> int
        result = java.io.DataInputStream.readInt(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36269() {
        v2 = this;
        v0 = v2.mCurrentInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readLong -> long
        result = java.io.DataInputStream.readLong(v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36272() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_36273() {
        v4 = this;
        v0 = v4.mCurrentInput; // java.io.DataInputStream
        // virtual: java.io.DataInputStream.readInt -> int
        result = java.io.DataInputStream.readInt(v0);
        v0 = result;
        if (v0 <= 0) goto L_0032;
        v1 = new byte[v0];
        v2 = v4.mCurrentInput; // java.io.DataInputStream
        java.io.DataInputStream.readFully(v2, v1);
        v2 = new java.lang.String();
        v3 = androidx.versionedparcelable.VersionedParcelStream.UTF_16; // static java.nio.charset.Charset
        v2 = /* new java.lang.String(v1, v3); */ java.lang.String.<init>(v2, v1, v3);
        return v2;
        v1 = 0;
        return v1;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36274() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_36276() {
        v2 = this;
        v3 = v8;
        androidx.versionedparcelable.VersionedParcelStream.closeField(v2);
        v0 = new androidx.versionedparcelable.VersionedParcelStream$FieldBuffer();
        v1 = v2.mMasterOutput; // java.io.DataOutputStream
        v0 = /* new androidx.versionedparcelable.VersionedParcelStream$FieldBuffer(v3, v1); */ androidx.versionedparcelable.VersionedParcelStream$FieldBuffer.<init>(v0, v3, v1);
        v2.mFieldBuffer = v0; // androidx.versionedparcelable.VersionedParcelStream$FieldBuffer
        v0 = v0.mDataStream; // java.io.DataOutputStream
        v2.mCurrentOutput = v0; // java.io.DataOutputStream
        return;
    }

    public void method_36277() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        if (v3 == null) goto L_0016;
        v2.mIgnoreParcelables = v4; // boolean
        return;
        v0 = new java.lang.RuntimeException();
        v1 = "Serialization of this object is not allowed";
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

    public void method_36279() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.writeBoolean(v0, v3);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36281() {
        v4 = this;
        v5 = v10;
        if (v5 == null) goto L_005e;
        // virtual: android.os.Bundle.keySet -> java.util.Set
        result = android.os.Bundle.keySet(v5);
        v0 = result;
        v1 = v4.mCurrentOutput; // java.io.DataOutputStream
        // interface: java.util.Set.size -> int
        result = java.util.Set.size(v0);
        v2 = result;
        java.io.DataOutputStream.writeInt(v1, v2);
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v0);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_005c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.lang.String) v0;
        androidx.versionedparcelable.VersionedParcelStream.writeString(v4, v2);
        // virtual: android.os.Bundle.get -> java.lang.Object
        result = android.os.Bundle.get(v5, v2);
        v3 = result;
        androidx.versionedparcelable.VersionedParcelStream.writeObject(v4, v3);
        goto L_002e;
        goto L_006a;
        v0 = v4.mCurrentOutput; // java.io.DataOutputStream
        v1 = -1;
        java.io.DataOutputStream.writeInt(v0, v1);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36282() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0024;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        v1 = v3.length;
        java.io.DataOutputStream.writeInt(v0, v1);
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.write(v0, v3);
        goto L_0030;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        v1 = -1;
        java.io.DataOutputStream.writeInt(v0, v1);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36283() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        if (v3 == null) goto L_002a;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.writeInt(v0, v5);
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.write(v0, v3, v4, v5);
        goto L_0036;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        v1 = -1;
        java.io.DataOutputStream.writeInt(v0, v1);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36284() {
        v2 = this;
        v3 = v0;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.writeDouble(v0, v3, v4);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36286() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.writeFloat(v0, v3);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36288() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.writeInt(v0, v3);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36290() {
        v2 = this;
        v3 = v0;
        v0 = v2.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.writeLong(v0, v3, v4);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36293() {
        v2 = this;
        v3 = v8;
        v0 = v2.mIgnoreParcelables; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = new java.lang.RuntimeException();
        v1 = "Parcelables cannot be written to an OutputStream";
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

    public void method_36294() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_0030;
        v0 = androidx.versionedparcelable.VersionedParcelStream.UTF_16; // static java.nio.charset.Charset
        // virtual: java.lang.String.getBytes -> byte[]
        result = java.lang.String.getBytes(v4, v0);
        v0 = result;
        v1 = v3.mCurrentOutput; // java.io.DataOutputStream
        v2 = v0.length;
        java.io.DataOutputStream.writeInt(v1, v2);
        v1 = v3.mCurrentOutput; // java.io.DataOutputStream
        java.io.DataOutputStream.write(v1, v0);
        goto L_003c;
        v0 = v3.mCurrentOutput; // java.io.DataOutputStream
        v1 = -1;
        java.io.DataOutputStream.writeInt(v0, v1);
        return;
        v0 = exception;
        v1 = new androidx.versionedparcelable.VersionedParcel$ParcelException();
        v1 = /* new androidx.versionedparcelable.VersionedParcel$ParcelException(v0); */ androidx.versionedparcelable.VersionedParcel$ParcelException.<init>(v1, v0);
        throw v1;
    }

    public void method_36295() {
        v2 = this;
        v3 = v8;
        v0 = v2.mIgnoreParcelables; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = new java.lang.RuntimeException();
        v1 = "Binders cannot be written to an OutputStream";
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

    public void method_36296() {
        v2 = this;
        v3 = v8;
        v0 = v2.mIgnoreParcelables; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = new java.lang.RuntimeException();
        v1 = "Binders cannot be written to an OutputStream";
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        throw v0;
    }

}
