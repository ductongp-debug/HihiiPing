package androidx.versionedparcelable;

// Decompiled from: Landroidx/versionedparcelable/VersionedParcel;
public abstract class VersionedParcel {

    // --- Static Fields ---
    private static final int EX_BAD_PARCELABLE;
    private static final int EX_ILLEGAL_ARGUMENT;
    private static final int EX_ILLEGAL_STATE;
    private static final int EX_NETWORK_MAIN_THREAD;
    private static final int EX_NULL_POINTER;
    private static final int EX_PARCELABLE;
    private static final int EX_SECURITY;
    private static final int EX_UNSUPPORTED_OPERATION;
    private static java.lang.String TAG;
    private static final int TYPE_BINDER;
    private static final int TYPE_PARCELABLE;
    private static final int TYPE_SERIALIZABLE;
    private static final int TYPE_STRING;
    private static final int TYPE_VERSIONED_PARCELABLE;

    static {
        v0 = "VersionedParcel";
        androidx.versionedparcelable.VersionedParcel.TAG = v0; // static java.lang.String
        return;
    }

    public void VersionedParcel() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private java.lang.Exception createException(int p0, java.lang.String p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        switch (v4) { /* packed/sparse-switch */ }
        v0 = new java.lang.RuntimeException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unknown exception code: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " msg ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.RuntimeException(v1); */ java.lang.RuntimeException.<init>(v0, v1);
        return v0;
        v0 = new java.lang.SecurityException();
        v0 = /* new java.lang.SecurityException(v5); */ java.lang.SecurityException.<init>(v0, v5);
        return v0;
        v0 = new android.os.BadParcelableException();
        v0 = /* new android.os.BadParcelableException(v5); */ android.os.BadParcelableException.<init>(v0, v5);
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(v5); */ java.lang.IllegalArgumentException.<init>(v0, v5);
        return v0;
        v0 = new java.lang.NullPointerException();
        v0 = /* new java.lang.NullPointerException(v5); */ java.lang.NullPointerException.<init>(v0, v5);
        return v0;
        v0 = new java.lang.IllegalStateException();
        v0 = /* new java.lang.IllegalStateException(v5); */ java.lang.IllegalStateException.<init>(v0, v5);
        return v0;
        v0 = new android.os.NetworkOnMainThreadException();
        v0 = /* new android.os.NetworkOnMainThreadException(); */ android.os.NetworkOnMainThreadException.<init>(v0);
        return v0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(v5); */ java.lang.UnsupportedOperationException.<init>(v0, v5);
        return v0;
        // virtual: androidx.versionedparcelable.VersionedParcel.readParcelable -> android.os.Parcelable
        result = androidx.versionedparcelable.VersionedParcel.readParcelable(v3);
        v0 = result;
        v0 = (java.lang.Exception) v0;
        return v0;
        v65527 = v65535;
        v0[v0] = v0;
        v0 = v72;
        // op_0x42
        if (v0 > 0) goto L_00d0;
        if (v0 > v0) goto L_00d4;
        v0 = cmpg-double(v0, v0);
        goto L_4800dc;
    }

    private static java.lang.Class findParcelClass(androidx.versionedparcelable.VersionedParcelable p0) {
        v2 = p0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v0 = result;
        // static: androidx.versionedparcelable.VersionedParcel.findParcelClass -> java.lang.Class
        result = androidx.versionedparcelable.VersionedParcel.findParcelClass(v0);
        v1 = result;
        return v1;
    }

    private static java.lang.Class findParcelClass(java.lang.Class p0) {
        v5 = p0;
        // virtual: java.lang.Class.getPackage -> java.lang.Package
        result = java.lang.Class.getPackage(v5);
        v0 = result;
        // virtual: java.lang.Package.getName -> java.lang.String
        result = java.lang.Package.getName(v0);
        v0 = result;
        v1 = 2;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v0;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v5);
        v3 = result;
        v4 = 1;
        v0[v1] = v3;
        v3 = "%s.%sParcelizer";
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v3, v1);
        v1 = result;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v5);
        v3 = result;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v1, v2, v3);
        v2 = result;
        return v2;
    }

    protected static java.lang.Throwable getRootCause(java.lang.Throwable p0) {
        v1 = p0;
        // virtual: java.lang.Throwable.getCause -> java.lang.Throwable
        result = java.lang.Throwable.getCause(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        // virtual: java.lang.Throwable.getCause -> java.lang.Throwable
        result = java.lang.Throwable.getCause(v1);
        v1 = result;
        goto L_0004;
        return v1;
    }

    private int getType(java.lang.Object p0) {
        v3 = this;
        v4 = p0;
        v0 = (v4 instanceof java.lang.String) ? 1 : 0;
        if (v0 == null) goto L_0014;
        v0 = 4;
        return v0;
        v0 = (v4 instanceof android.os.Parcelable) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = 2;
        return v0;
        v0 = (v4 instanceof androidx.versionedparcelable.VersionedParcelable) ? 1 : 0;
        if (v0 == null) goto L_002c;
        v0 = 1;
        return v0;
        v0 = (v4 instanceof java.io.Serializable) ? 1 : 0;
        if (v0 == null) goto L_0038;
        v0 = 3;
        return v0;
        v0 = (v4 instanceof android.os.IBinder) ? 1 : 0;
        if (v0 == null) goto L_0044;
        v0 = 5;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v2 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " cannot be VersionedParcelled";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private java.util.Collection readCollection(int p0, java.util.Collection p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v3);
        v0 = result;
        v1 = 0;
        if (v0 >= 0) goto L_001c;
        return v1;
        if (v0 == null) goto L_00ae;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v3);
        v2 = result;
        if (v0 >= 0) goto L_002e;
        return v1;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_00ae;
        if (v0 <= 0) goto L_00ae;
        // virtual: androidx.versionedparcelable.VersionedParcel.readStrongBinder -> android.os.IBinder
        result = androidx.versionedparcelable.VersionedParcel.readStrongBinder(v3);
        v1 = result;
        // interface: java.util.Collection.add -> boolean
        result = java.util.Collection.add(v5, v1);
        v0 = v0 + -1;
        goto L_0036;
        if (v0 <= 0) goto L_00ae;
        // virtual: androidx.versionedparcelable.VersionedParcel.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcel.readString(v3);
        v1 = result;
        // interface: java.util.Collection.add -> boolean
        result = java.util.Collection.add(v5, v1);
        v0 = v0 + -1;
        goto L_004e;
        if (v0 <= 0) goto L_00ae;
        // virtual: androidx.versionedparcelable.VersionedParcel.readSerializable -> java.io.Serializable
        result = androidx.versionedparcelable.VersionedParcel.readSerializable(v3);
        v1 = result;
        // interface: java.util.Collection.add -> boolean
        result = java.util.Collection.add(v5, v1);
        v0 = v0 + -1;
        goto L_0066;
        if (v0 <= 0) goto L_00ae;
        // virtual: androidx.versionedparcelable.VersionedParcel.readParcelable -> android.os.Parcelable
        result = androidx.versionedparcelable.VersionedParcel.readParcelable(v3);
        v1 = result;
        // interface: java.util.Collection.add -> boolean
        result = java.util.Collection.add(v5, v1);
        v0 = v0 + -1;
        goto L_007e;
        if (v0 <= 0) goto L_00ae;
        // virtual: androidx.versionedparcelable.VersionedParcel.readVersionedParcelable -> androidx.versionedparcelable.VersionedParcelable
        result = androidx.versionedparcelable.VersionedParcel.readVersionedParcelable(v3);
        v1 = result;
        // interface: java.util.Collection.add -> boolean
        result = java.util.Collection.add(v5, v1);
        v0 = v0 + -1;
        goto L_0096;
        return v5;
        v0 = v0;
        if (v0 < v0) goto L_00b8;
        goto L_00bc;
        v0 = byte.class;
        return v0;
        v0 = v0;
    }

    private java.lang.Exception readException(int p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // direct: androidx.versionedparcelable.VersionedParcel.createException -> java.lang.Exception
        result = androidx.versionedparcelable.VersionedParcel.createException(v1, v2, v3);
        v0 = result;
        return v0;
    }

    private int readExceptionCode() {
        v1 = this;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v1);
        v0 = result;
        return v0;
    }

    protected static androidx.versionedparcelable.VersionedParcelable readFromParcel(java.lang.String p0, androidx.versionedparcelable.VersionedParcel p1) {
        v6 = p0;
        v7 = p1;
        v0 = androidx.versionedparcelable.VersionedParcel.class;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v0);
        v1 = result;
        v2 = 1;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v6, v2, v1);
        v1 = result;
        v3 = "read";
        v4 = new java.lang.Class[v2];
        v5 = 0;
        v0[v4] = v0;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v1, v3, v4);
        v0 = result;
        v3 = 0;
        v2 = new java.lang.Object[v2];
        v0[v2] = v7;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v2);
        v0 = result;
        v0 = (androidx.versionedparcelable.VersionedParcelable) v0;
        return v0;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered ClassNotFoundException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered NoSuchMethodException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v1 = result;
        v1 = (v1 instanceof java.lang.RuntimeException) ? 1 : 0;
        if (v1 == null) goto L_0096;
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v1 = result;
        v1 = (java.lang.RuntimeException) v0;
        throw v1;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered InvocationTargetException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered IllegalAccessException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
    }

    private void writeCollection(java.util.Collection p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v5, v7);
        if (v6 != null) goto L_0020;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v5, v0);
        return;
        // interface: java.util.Collection.size -> int
        result = java.util.Collection.size(v6);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeInt(v5, v0);
        if (v0 <= 0) goto L_0132;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v6);
        v1 = result;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v1 = result;
        // direct: androidx.versionedparcelable.VersionedParcel.getType -> int
        result = androidx.versionedparcelable.VersionedParcel.getType(v5, v1);
        v1 = result;
        androidx.versionedparcelable.VersionedParcel.writeInt(v5, v1);
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0132;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v6);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0132;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v4 = v3;
        v4 = (android.os.IBinder) v0;
        androidx.versionedparcelable.VersionedParcel.writeStrongBinder(v5, v4);
        goto L_0062;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v6);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_00ae;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v4 = v3;
        v4 = (java.lang.String) v0;
        androidx.versionedparcelable.VersionedParcel.writeString(v5, v4);
        goto L_008c;
        goto L_0132;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v6);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_00da;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v4 = v3;
        v4 = (java.io.Serializable) v0;
        androidx.versionedparcelable.VersionedParcel.writeSerializable(v5, v4);
        goto L_00b8;
        goto L_0132;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v6);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0106;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v4 = v3;
        v4 = (android.os.Parcelable) v0;
        androidx.versionedparcelable.VersionedParcel.writeParcelable(v5, v4);
        goto L_00e4;
        goto L_0132;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v6);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0132;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v4 = v3;
        v4 = (androidx.versionedparcelable.VersionedParcelable) v0;
        androidx.versionedparcelable.VersionedParcel.writeVersionedParcelable(v5, v4);
        goto L_0110;
        return;
        v0 = v0;
        v0.availMem = v0; // long
        v0 = v0[v0];
        v0 = cmpg-double(v0, v0);
        v0 = "";
        v0 = v0;
    }

    private void writeSerializable(java.io.Serializable p0) {
        v6 = this;
        v7 = p0;
        if (v7 != null) goto L_0016;
        v0 = 0;
        androidx.versionedparcelable.VersionedParcel.writeString(v6, v0);
        return;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v7);
        v0 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeString(v6, v0);
        v1 = new java.io.ByteArrayOutputStream();
        v1 = /* new java.io.ByteArrayOutputStream(); */ java.io.ByteArrayOutputStream.<init>(v1);
        v2 = new java.io.ObjectOutputStream();
        v2 = /* new java.io.ObjectOutputStream(v1); */ java.io.ObjectOutputStream.<init>(v2, v1);
        java.io.ObjectOutputStream.writeObject(v2, v7);
        java.io.ObjectOutputStream.close(v2);
        // virtual: java.io.ByteArrayOutputStream.toByteArray -> byte[]
        result = java.io.ByteArrayOutputStream.toByteArray(v1);
        v3 = result;
        androidx.versionedparcelable.VersionedParcel.writeByteArray(v6, v3);
        return;
        v2 = exception;
        v3 = new java.lang.RuntimeException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "VersionedParcelable encountered IOException writing serializable object (name = ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v5 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v3 = /* new java.lang.RuntimeException(v4, v2); */ java.lang.RuntimeException.<init>(v3, v4, v2);
        throw v3;
    }

    protected static void writeToParcel(androidx.versionedparcelable.VersionedParcelable p0, androidx.versionedparcelable.VersionedParcel p1) {
        v7 = p0;
        v8 = p1;
        // static: androidx.versionedparcelable.VersionedParcel.findParcelClass -> java.lang.Class
        result = androidx.versionedparcelable.VersionedParcel.findParcelClass(v7);
        v0 = result;
        v1 = "write";
        v2 = 2;
        v3 = new java.lang.Class[v2];
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v7);
        v4 = result;
        v5 = 0;
        v0[v3] = v4;
        v4 = androidx.versionedparcelable.VersionedParcel.class;
        v6 = 1;
        v0[v3] = v4;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v1, v3);
        v1 = result;
        v3 = 0;
        v2 = new java.lang.Object[v2];
        v0[v2] = v7;
        v0[v2] = v8;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v1, v3, v2);
        return;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered ClassNotFoundException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered NoSuchMethodException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v1 = result;
        v1 = (v1 instanceof java.lang.RuntimeException) ? 1 : 0;
        if (v1 == null) goto L_009c;
        // virtual: java.lang.reflect.InvocationTargetException.getCause -> java.lang.Throwable
        result = java.lang.reflect.InvocationTargetException.getCause(v0);
        v1 = result;
        v1 = (java.lang.RuntimeException) v0;
        throw v1;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered InvocationTargetException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "VersionedParcel encountered IllegalAccessException";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
    }

    private void writeVersionedParcelableCreator(androidx.versionedparcelable.VersionedParcelable p0) {
        v5 = this;
        v6 = p0;
        v0 = 0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v1 = result;
        // static: androidx.versionedparcelable.VersionedParcel.findParcelClass -> java.lang.Class
        result = androidx.versionedparcelable.VersionedParcel.findParcelClass(v1);
        v1 = result;
        v0 = v1;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v1 = result;
        androidx.versionedparcelable.VersionedParcel.writeString(v5, v1);
        return;
        v1 = exception;
        v2 = new java.lang.RuntimeException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v4 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " does not have a Parcelizer";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.RuntimeException(v3, v1); */ java.lang.RuntimeException.<init>(v2, v3, v1);
        throw v2;
    }

    protected abstract void method_36031();

    protected abstract void method_36033();

    public void method_36038() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    protected void method_36039() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v0 = result;
        v1 = 0;
        if (v0 >= 0) goto L_0018;
        return v1;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(v0); */ java.util.ArrayList.<init>(v2, v0);
        if (v0 == null) goto L_00b4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v3 = result;
        if (v0 >= 0) goto L_0034;
        return v1;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_00b4;
        if (v0 <= 0) goto L_00b4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readStrongBinder -> android.os.IBinder
        result = androidx.versionedparcelable.VersionedParcel.readStrongBinder(v4);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        v0 = v0 + -1;
        goto L_003c;
        if (v0 <= 0) goto L_00b4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcel.readString(v4);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        v0 = v0 + -1;
        goto L_0054;
        if (v0 <= 0) goto L_00b4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readSerializable -> java.io.Serializable
        result = androidx.versionedparcelable.VersionedParcel.readSerializable(v4);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        v0 = v0 + -1;
        goto L_006c;
        if (v0 <= 0) goto L_00b4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readParcelable -> android.os.Parcelable
        result = androidx.versionedparcelable.VersionedParcel.readParcelable(v4);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        v0 = v0 + -1;
        goto L_0084;
        if (v0 <= 0) goto L_00b4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readVersionedParcelable -> androidx.versionedparcelable.VersionedParcelable
        result = androidx.versionedparcelable.VersionedParcel.readVersionedParcelable(v4);
        v1 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v1);
        v0 = v0 + -1;
        goto L_009c;
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v2, v5);
        v1 = result;
        return v1;
        v0 = v0;
        if (v0 < v0) goto L_00c8;
        goto L_00cc;
        v0 = byte.class;
        return v0;
        v0 = v0;
    }

    public void method_36040() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readArray -> java.lang.Object[]
        result = androidx.versionedparcelable.VersionedParcel.readArray(v1, v2);
        v0 = result;
        return v0;
    }

    protected abstract void method_36041();

    public void method_36042() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readBoolean -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readBoolean(v1);
        v0 = result;
        return v0;
    }

    protected void method_36043() {
        v4 = this;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v0 = result;
        if (v0 >= 0) goto L_0014;
        v1 = 0;
        return v1;
        v1 = new boolean[v0];
        v2 = 0;
        if (v2 >= v0) goto L_003a;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v3 = result;
        if (v3 == null) goto L_002e;
        v3 = 1;
        goto L_0030;
        v3 = 0;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_001a;
        return v1;
    }

    public void method_36044() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readBooleanArray -> boolean[]
        result = androidx.versionedparcelable.VersionedParcel.readBooleanArray(v1);
        v0 = result;
        return v0;
    }

    protected abstract void method_36045();

    public void method_36046() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readBundle -> android.os.Bundle
        result = androidx.versionedparcelable.VersionedParcel.readBundle(v1);
        v0 = result;
        return v0;
    }

    public void method_36047() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v1);
        v0 = result;
        v0 = v0 & 255;
        v0 = (byte) v0;
        return v0;
    }

    protected abstract void method_36048();

    public void method_36049() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readByteArray -> byte[]
        result = androidx.versionedparcelable.VersionedParcel.readByteArray(v1);
        v0 = result;
        return v0;
    }

    public void method_36050() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v4, v6);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v5;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v0 = result;
        if (v0 >= 0) goto L_002a;
        v1 = 0;
        return v1;
        v1 = new char[v0];
        v2 = 0;
        if (v2 >= v0) goto L_0048;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v3 = result;
        v3 = (char) v3;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_0030;
        return v1;
    }

    protected abstract void method_36052();

    public void method_36053() {
        v2 = this;
        v3 = v0;
        v5 = v12;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v2, v5);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v3;
        // virtual: androidx.versionedparcelable.VersionedParcel.readDouble -> double
        result = androidx.versionedparcelable.VersionedParcel.readDouble(v2);
        v0 = result;
        return v0;
    }

    protected void method_36054() {
        v5 = this;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v5);
        v0 = result;
        if (v0 >= 0) goto L_0014;
        v1 = 0;
        return v1;
        v1 = new double[v0];
        v2 = 0;
        if (v2 >= v0) goto L_0030;
        // virtual: androidx.versionedparcelable.VersionedParcel.readDouble -> double
        result = androidx.versionedparcelable.VersionedParcel.readDouble(v5);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_001a;
        return v1;
    }

    public void method_36055() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readDoubleArray -> double[]
        result = androidx.versionedparcelable.VersionedParcel.readDoubleArray(v1);
        v0 = result;
        return v0;
    }

    public void method_36057() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v3, v5);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v4;
        // direct: androidx.versionedparcelable.VersionedParcel.readExceptionCode -> int
        result = androidx.versionedparcelable.VersionedParcel.readExceptionCode(v3);
        v0 = result;
        if (v0 == null) goto L_0038;
        // virtual: androidx.versionedparcelable.VersionedParcel.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcel.readString(v3);
        v1 = result;
        // direct: androidx.versionedparcelable.VersionedParcel.readException -> java.lang.Exception
        result = androidx.versionedparcelable.VersionedParcel.readException(v3, v0, v1);
        v2 = result;
        return v2;
        return v4;
    }

    protected abstract void method_36059();

    protected abstract void method_36060();

    public void method_36061() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readFloat -> float
        result = androidx.versionedparcelable.VersionedParcel.readFloat(v1);
        v0 = result;
        return v0;
    }

    protected void method_36062() {
        v4 = this;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v0 = result;
        if (v0 >= 0) goto L_0014;
        v1 = 0;
        return v1;
        v1 = new float[v0];
        v2 = 0;
        if (v2 >= v0) goto L_0030;
        // virtual: androidx.versionedparcelable.VersionedParcel.readFloat -> float
        result = androidx.versionedparcelable.VersionedParcel.readFloat(v4);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_001a;
        return v1;
    }

    public void method_36063() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readFloatArray -> float[]
        result = androidx.versionedparcelable.VersionedParcel.readFloatArray(v1);
        v0 = result;
        return v0;
    }

    protected abstract void method_36065();

    public void method_36066() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v1);
        v0 = result;
        return v0;
    }

    protected void method_36067() {
        v4 = this;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v0 = result;
        if (v0 >= 0) goto L_0014;
        v1 = 0;
        return v1;
        v1 = new int[v0];
        v2 = 0;
        if (v2 >= v0) goto L_0030;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v4);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_001a;
        return v1;
    }

    public void method_36068() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readIntArray -> int[]
        result = androidx.versionedparcelable.VersionedParcel.readIntArray(v1);
        v0 = result;
        return v0;
    }

    public void method_36069() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        // direct: androidx.versionedparcelable.VersionedParcel.readCollection -> java.util.Collection
        result = androidx.versionedparcelable.VersionedParcel.readCollection(v1, v3, v0);
        v0 = result;
        v0 = (java.util.List) v0;
        return v0;
    }

    protected abstract void method_36070();

    public void method_36071() {
        v2 = this;
        v3 = v0;
        v5 = v12;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v2, v5);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v3;
        // virtual: androidx.versionedparcelable.VersionedParcel.readLong -> long
        result = androidx.versionedparcelable.VersionedParcel.readLong(v2);
        v0 = result;
        return v0;
    }

    protected void method_36072() {
        v5 = this;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v5);
        v0 = result;
        if (v0 >= 0) goto L_0014;
        v1 = 0;
        return v1;
        v1 = new long[v0];
        v2 = 0;
        if (v2 >= v0) goto L_0030;
        // virtual: androidx.versionedparcelable.VersionedParcel.readLong -> long
        result = androidx.versionedparcelable.VersionedParcel.readLong(v5);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_001a;
        return v1;
    }

    public void method_36073() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readLongArray -> long[]
        result = androidx.versionedparcelable.VersionedParcel.readLongArray(v1);
        v0 = result;
        return v0;
    }

    protected abstract void method_36074();

    public void method_36075() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readParcelable -> android.os.Parcelable
        result = androidx.versionedparcelable.VersionedParcel.readParcelable(v1);
        v0 = result;
        return v0;
    }

    protected void method_36076() {
        v8 = this;
        v0 = ")";
        // virtual: androidx.versionedparcelable.VersionedParcel.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcel.readString(v8);
        v1 = result;
        if (v1 != null) goto L_001a;
        v0 = 0;
        return v0;
        // virtual: androidx.versionedparcelable.VersionedParcel.readByteArray -> byte[]
        result = androidx.versionedparcelable.VersionedParcel.readByteArray(v8);
        v2 = result;
        v3 = new java.io.ByteArrayInputStream();
        v3 = /* new java.io.ByteArrayInputStream(v2); */ java.io.ByteArrayInputStream.<init>(v3, v2);
        v4 = new androidx.versionedparcelable.VersionedParcel$1();
        v4 = /* new androidx.versionedparcelable.VersionedParcel$1(v8, v3); */ androidx.versionedparcelable.VersionedParcel$1.<init>(v4, v8, v3);
        // virtual: java.io.ObjectInputStream.readObject -> java.lang.Object
        result = java.io.ObjectInputStream.readObject(v4);
        v5 = result;
        v5 = (java.io.Serializable) v0;
        return v5;
        v4 = exception;
        v5 = new java.lang.RuntimeException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v0 = result;
        v5 = /* new java.lang.RuntimeException(v0, v4); */ java.lang.RuntimeException.<init>(v5, v0, v4);
        throw v5;
        v4 = exception;
        v5 = new java.lang.RuntimeException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "VersionedParcelable encountered IOException reading a Serializable object (name = ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v0 = result;
        v5 = /* new java.lang.RuntimeException(v0, v4); */ java.lang.RuntimeException.<init>(v5, v0, v4);
        throw v5;
    }

    public void method_36077() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        v0 = new androidx.collection.ArraySet();
        v0 = /* new androidx.collection.ArraySet(); */ androidx.collection.ArraySet.<init>(v0);
        // direct: androidx.versionedparcelable.VersionedParcel.readCollection -> java.util.Collection
        result = androidx.versionedparcelable.VersionedParcel.readCollection(v1, v3, v0);
        v0 = result;
        v0 = (java.util.Set) v0;
        return v0;
    }

    public void method_36078() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v3, v5);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readBoolean -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readBoolean(v3);
        v0 = result;
        if (v0 == null) goto L_0042;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v3);
        v0 = result;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v3);
        v1 = result;
        v2 = new android.util.Size();
        v2 = /* new android.util.Size(v0, v1); */ android.util.Size.<init>(v2, v0, v1);
        return v2;
        v0 = 0;
        return v0;
    }

    public void method_36079() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v3, v5);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v4;
        // virtual: androidx.versionedparcelable.VersionedParcel.readBoolean -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readBoolean(v3);
        v0 = result;
        if (v0 == null) goto L_0042;
        // virtual: androidx.versionedparcelable.VersionedParcel.readFloat -> float
        result = androidx.versionedparcelable.VersionedParcel.readFloat(v3);
        v0 = result;
        // virtual: androidx.versionedparcelable.VersionedParcel.readFloat -> float
        result = androidx.versionedparcelable.VersionedParcel.readFloat(v3);
        v1 = result;
        v2 = new android.util.SizeF();
        v2 = /* new android.util.SizeF(v0, v1); */ android.util.SizeF.<init>(v2, v0, v1);
        return v2;
        v0 = 0;
        return v0;
    }

    public void method_36080() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v5, v7);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v6;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v5);
        v0 = result;
        if (v0 >= 0) goto L_002a;
        v1 = 0;
        return v1;
        v1 = new android.util.SparseBooleanArray();
        v1 = /* new android.util.SparseBooleanArray(v0); */ android.util.SparseBooleanArray.<init>(v1, v0);
        v2 = 0;
        if (v2 >= v0) goto L_0056;
        // virtual: androidx.versionedparcelable.VersionedParcel.readInt -> int
        result = androidx.versionedparcelable.VersionedParcel.readInt(v5);
        v3 = result;
        // virtual: androidx.versionedparcelable.VersionedParcel.readBoolean -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readBoolean(v5);
        v4 = result;
        android.util.SparseBooleanArray.put(v1, v3, v4);
        v2 = v2 + 1;
        goto L_0036;
        return v1;
    }

    protected abstract void method_36081();

    public void method_36082() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcel.readString(v1);
        v0 = result;
        return v0;
    }

    protected abstract void method_36083();

    public void method_36084() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readStrongBinder -> android.os.IBinder
        result = androidx.versionedparcelable.VersionedParcel.readStrongBinder(v1);
        v0 = result;
        return v0;
    }

    protected void method_36085() {
        v2 = this;
        // virtual: androidx.versionedparcelable.VersionedParcel.readString -> java.lang.String
        result = androidx.versionedparcelable.VersionedParcel.readString(v2);
        v0 = result;
        if (v0 != null) goto L_0014;
        v1 = 0;
        return v1;
        // virtual: androidx.versionedparcelable.VersionedParcel.createSubParcel -> androidx.versionedparcelable.VersionedParcel
        result = androidx.versionedparcelable.VersionedParcel.createSubParcel(v2);
        v1 = result;
        // static: androidx.versionedparcelable.VersionedParcel.readFromParcel -> androidx.versionedparcelable.VersionedParcelable
        result = androidx.versionedparcelable.VersionedParcel.readFromParcel(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_36086() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.versionedparcelable.VersionedParcel.readField -> boolean
        result = androidx.versionedparcelable.VersionedParcel.readField(v1, v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return v2;
        // virtual: androidx.versionedparcelable.VersionedParcel.readVersionedParcelable -> androidx.versionedparcelable.VersionedParcelable
        result = androidx.versionedparcelable.VersionedParcel.readVersionedParcelable(v1);
        v0 = result;
        return v0;
    }

    protected abstract void method_36087();

    public void method_36088() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    protected void method_36089() {
        v4 = this;
        v5 = v10;
        if (v5 != null) goto L_0016;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v4, v0);
        return;
        v0 = v5.length;
        v1 = 0;
        androidx.versionedparcelable.VersionedParcel.writeInt(v4, v0);
        if (v0 <= 0) goto L_00b8;
        v2 = 0;
        v2 = v0[v5];
        // direct: androidx.versionedparcelable.VersionedParcel.getType -> int
        result = androidx.versionedparcelable.VersionedParcel.getType(v4, v2);
        v2 = result;
        androidx.versionedparcelable.VersionedParcel.writeInt(v4, v2);
        switch (v2) { /* packed/sparse-switch */ }
        goto L_00b8;
        if (v1 >= v0) goto L_00b8;
        v3 = v0[v5];
        v3 = (android.os.IBinder) v0;
        androidx.versionedparcelable.VersionedParcel.writeStrongBinder(v4, v3);
        v1 = v1 + 1;
        goto L_0040;
        if (v1 >= v0) goto L_00b8;
        v3 = v0[v5];
        v3 = (java.lang.String) v0;
        androidx.versionedparcelable.VersionedParcel.writeString(v4, v3);
        v1 = v1 + 1;
        goto L_0058;
        if (v1 >= v0) goto L_00b8;
        v3 = v0[v5];
        v3 = (java.io.Serializable) v0;
        androidx.versionedparcelable.VersionedParcel.writeSerializable(v4, v3);
        v1 = v1 + 1;
        goto L_0070;
        if (v1 >= v0) goto L_00b8;
        v3 = v0[v5];
        v3 = (android.os.Parcelable) v0;
        androidx.versionedparcelable.VersionedParcel.writeParcelable(v4, v3);
        v1 = v1 + 1;
        goto L_0088;
        if (v1 >= v0) goto L_00b8;
        v3 = v0[v5];
        v3 = (androidx.versionedparcelable.VersionedParcelable) v0;
        androidx.versionedparcelable.VersionedParcel.writeVersionedParcelable(v4, v3);
        v1 = v1 + 1;
        goto L_00a0;
        return;
        v0 = v0;
        if (v0 < v0) goto L_00c4;
        goto L_00c8;
        v0 = byte.class;
        return v0;
        v0 = v0;
    }

    public void method_36090() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeArray(v0, v1);
        return;
    }

    protected abstract void method_36091();

    public void method_36092() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeBoolean(v0, v1);
        return;
    }

    protected void method_36093() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_002c;
        v0 = v4.length;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        v1 = 0;
        if (v1 >= v0) goto L_002a;
        v2 = v0[v4];
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v2);
        v1 = v1 + 1;
        goto L_0016;
        goto L_0034;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        return;
    }

    public void method_36094() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeBooleanArray(v0, v1);
        return;
    }

    protected abstract void method_36095();

    public void method_36096() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeBundle(v0, v1);
        return;
    }

    public void method_36097() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeInt(v0, v1);
        return;
    }

    protected abstract void method_36098();

    public void method_36099() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeByteArray(v0, v1);
        return;
    }

    protected abstract void method_36100();

    public void method_36101() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v4);
        androidx.versionedparcelable.VersionedParcel.writeByteArray(v0, v1, v2, v3);
        return;
    }

    public void method_36102() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v3, v5);
        if (v4 == null) goto L_0036;
        v0 = v4.length;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        v1 = 0;
        if (v1 >= v0) goto L_0034;
        v2 = v0[v4];
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v2);
        v1 = v1 + 1;
        goto L_0020;
        goto L_003e;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        return;
    }

    protected abstract void method_36104();

    public void method_36105() {
        v0 = this;
        v1 = v0;
        v3 = v10;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v3);
        androidx.versionedparcelable.VersionedParcel.writeDouble(v0, v1, v2);
        return;
    }

    protected void method_36106() {
        v4 = this;
        v5 = v10;
        if (v5 == null) goto L_002c;
        v0 = v5.length;
        androidx.versionedparcelable.VersionedParcel.writeInt(v4, v0);
        v1 = 0;
        if (v1 >= v0) goto L_002a;
        v2 = v0[v5];
        androidx.versionedparcelable.VersionedParcel.writeDouble(v4, v2, v3);
        v1 = v1 + 1;
        goto L_0016;
        goto L_0034;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v4, v0);
        return;
    }

    public void method_36107() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeDoubleArray(v0, v1);
        return;
    }

    public void method_36108() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v3, v5);
        if (v4 != null) goto L_001e;
        androidx.versionedparcelable.VersionedParcel.writeNoException(v3);
        return;
        v0 = 0;
        v1 = (v4 instanceof android.os.Parcelable) ? 1 : 0;
        if (v1 == null) goto L_004e;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v1 = result;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v1);
        v1 = result;
        v2 = android.os.Parcelable.class;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v2);
        v2 = result;
        if (v1 != v2) goto L_004e;
        v0 = -9;
        goto L_00a0;
        v1 = (v4 instanceof java.lang.SecurityException) ? 1 : 0;
        if (v1 == null) goto L_005a;
        v0 = -1;
        goto L_00a0;
        v1 = (v4 instanceof android.os.BadParcelableException) ? 1 : 0;
        if (v1 == null) goto L_0066;
        v0 = -2;
        goto L_00a0;
        v1 = (v4 instanceof java.lang.IllegalArgumentException) ? 1 : 0;
        if (v1 == null) goto L_0072;
        v0 = -3;
        goto L_00a0;
        v1 = (v4 instanceof java.lang.NullPointerException) ? 1 : 0;
        if (v1 == null) goto L_007e;
        v0 = -4;
        goto L_00a0;
        v1 = (v4 instanceof java.lang.IllegalStateException) ? 1 : 0;
        if (v1 == null) goto L_008a;
        v0 = -5;
        goto L_00a0;
        v1 = (v4 instanceof android.os.NetworkOnMainThreadException) ? 1 : 0;
        if (v1 == null) goto L_0096;
        v0 = -6;
        goto L_00a0;
        v1 = (v4 instanceof java.lang.UnsupportedOperationException) ? 1 : 0;
        if (v1 == null) goto L_00a0;
        v0 = -7;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        if (v0 != null) goto L_00c6;
        v1 = (v4 instanceof java.lang.RuntimeException) ? 1 : 0;
        if (v1 == null) goto L_00ba;
        v1 = v4;
        v1 = (java.lang.RuntimeException) v0;
        throw v1;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v4); */ java.lang.RuntimeException.<init>(v1, v4);
        throw v1;
        // virtual: java.lang.Exception.getMessage -> java.lang.String
        result = java.lang.Exception.getMessage(v4);
        v1 = result;
        androidx.versionedparcelable.VersionedParcel.writeString(v3, v1);
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00e8;
        v1 = v4;
        v1 = (android.os.Parcelable) v0;
        androidx.versionedparcelable.VersionedParcel.writeParcelable(v3, v1);
        return;
        v0 = v0;
        // op_0xf7
        // op_0xff
        v0 = v0;
    }

    protected abstract void method_36109();

    public void method_36110() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeFloat(v0, v1);
        return;
    }

    protected void method_36111() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_002c;
        v0 = v4.length;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        v1 = 0;
        if (v1 >= v0) goto L_002a;
        v2 = v0[v4];
        androidx.versionedparcelable.VersionedParcel.writeFloat(v3, v2);
        v1 = v1 + 1;
        goto L_0016;
        goto L_0034;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        return;
    }

    public void method_36112() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeFloatArray(v0, v1);
        return;
    }

    protected abstract void method_36113();

    public void method_36114() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeInt(v0, v1);
        return;
    }

    protected void method_36115() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_002c;
        v0 = v4.length;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        v1 = 0;
        if (v1 >= v0) goto L_002a;
        v2 = v0[v4];
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v2);
        v1 = v1 + 1;
        goto L_0016;
        goto L_0034;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        return;
    }

    public void method_36116() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeIntArray(v0, v1);
        return;
    }

    public void method_36117() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.writeCollection(v0, v1, v2);
        return;
    }

    protected abstract void method_36118();

    public void method_36119() {
        v0 = this;
        v1 = v0;
        v3 = v10;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v3);
        androidx.versionedparcelable.VersionedParcel.writeLong(v0, v1, v2);
        return;
    }

    protected void method_36120() {
        v4 = this;
        v5 = v10;
        if (v5 == null) goto L_002c;
        v0 = v5.length;
        androidx.versionedparcelable.VersionedParcel.writeInt(v4, v0);
        v1 = 0;
        if (v1 >= v0) goto L_002a;
        v2 = v0[v5];
        androidx.versionedparcelable.VersionedParcel.writeLong(v4, v2, v3);
        v1 = v1 + 1;
        goto L_0016;
        goto L_0034;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v4, v0);
        return;
    }

    public void method_36121() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeLongArray(v0, v1);
        return;
    }

    protected void method_36122() {
        v1 = this;
        v0 = 0;
        androidx.versionedparcelable.VersionedParcel.writeInt(v1, v0);
        return;
    }

    protected abstract void method_36123();

    public void method_36124() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeParcelable(v0, v1);
        return;
    }

    public void method_36126() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeSerializable(v0, v1);
        return;
    }

    public void method_36127() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.writeCollection(v0, v1, v2);
        return;
    }

    public void method_36128() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v1, v3);
        if (v2 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        androidx.versionedparcelable.VersionedParcel.writeBoolean(v1, v0);
        if (v2 == null) goto L_0042;
        // virtual: android.util.Size.getWidth -> int
        result = android.util.Size.getWidth(v2);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeInt(v1, v0);
        // virtual: android.util.Size.getHeight -> int
        result = android.util.Size.getHeight(v2);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeInt(v1, v0);
        return;
    }

    public void method_36129() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v1, v3);
        if (v2 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        androidx.versionedparcelable.VersionedParcel.writeBoolean(v1, v0);
        if (v2 == null) goto L_0042;
        // virtual: android.util.SizeF.getWidth -> float
        result = android.util.SizeF.getWidth(v2);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeFloat(v1, v0);
        // virtual: android.util.SizeF.getHeight -> float
        result = android.util.SizeF.getHeight(v2);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeFloat(v1, v0);
        return;
    }

    public void method_36130() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v3, v5);
        if (v4 != null) goto L_0020;
        v0 = -1;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        return;
        // virtual: android.util.SparseBooleanArray.size -> int
        result = android.util.SparseBooleanArray.size(v4);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v0);
        v1 = 0;
        if (v1 >= v0) goto L_0056;
        // virtual: android.util.SparseBooleanArray.keyAt -> int
        result = android.util.SparseBooleanArray.keyAt(v4, v1);
        v2 = result;
        androidx.versionedparcelable.VersionedParcel.writeInt(v3, v2);
        // virtual: android.util.SparseBooleanArray.valueAt -> boolean
        result = android.util.SparseBooleanArray.valueAt(v4, v1);
        v2 = result;
        androidx.versionedparcelable.VersionedParcel.writeBoolean(v3, v2);
        v1 = v1 + 1;
        goto L_0030;
        return;
    }

    protected abstract void method_36131();

    public void method_36132() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeString(v0, v1);
        return;
    }

    protected abstract void method_36133();

    public void method_36134() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeStrongBinder(v0, v1);
        return;
    }

    protected abstract void method_36135();

    public void method_36136() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeStrongInterface(v0, v1);
        return;
    }

    protected void method_36138() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_0016;
        v0 = 0;
        androidx.versionedparcelable.VersionedParcel.writeString(v1, v0);
        return;
        androidx.versionedparcelable.VersionedParcel.writeVersionedParcelableCreator(v1, v2);
        // virtual: androidx.versionedparcelable.VersionedParcel.createSubParcel -> androidx.versionedparcelable.VersionedParcel
        result = androidx.versionedparcelable.VersionedParcel.createSubParcel(v1);
        v0 = result;
        androidx.versionedparcelable.VersionedParcel.writeToParcel(v2, v0);
        androidx.versionedparcelable.VersionedParcel.closeField(v0);
        return;
    }

    public void method_36139() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.versionedparcelable.VersionedParcel.setOutputField(v0, v2);
        androidx.versionedparcelable.VersionedParcel.writeVersionedParcelable(v0, v1);
        return;
    }

}
