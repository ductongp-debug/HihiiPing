package android.support.v4.os;

// Decompiled from: Landroid/support/v4/os/IResultReceiver;
public interface IResultReceiver extends android.os.IInterface {


    public abstract void send(int p0, android.os.Bundle p1);

}

// --- Inner/Anonymous class: IResultReceiver$Stub$Proxy ---
// Decompiled from: Landroid/support/v4/os/IResultReceiver$Stub$Proxy;
 class IResultReceiver$Stub$Proxy implements android.support.v4.os.IResultReceiver {


    // --- Instance Fields ---
    private android.os.IBinder mRemote;

     void Proxy(android.os.IBinder p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mRemote = v1; // android.os.IBinder
        return;
    }

    public int computeHorizontalScrollExtent() {
        v1 = this;
        v0 = v1.mRemote; // android.os.IBinder
        return v0;
    }

    public int computeHorizontalScrollOffset() {
        v1 = this;
        v0 = "android.support.v4.os.IResultReceiver";
        return v0;
    }

    public int computeHorizontalScrollRange() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // static: android.os.Parcel.obtain -> android.os.Parcel
        result = android.os.Parcel.obtain();
        v0 = result;
        v1 = "android.support.v4.os.IResultReceiver";
        android.os.Parcel.writeInterfaceToken(v0, v1);
        android.os.Parcel.writeInt(v0, v5);
        v1 = 0;
        v2 = 1;
        if (v6 == null) goto L_003c;
        android.os.Parcel.writeInt(v0, v2);
        android.os.Bundle.writeToParcel(v6, v0, v1);
        goto L_0042;
        android.os.Parcel.writeInt(v0, v1);
        v1 = v4.mRemote; // android.os.IBinder
        v3 = 0;
        // interface: android.os.IBinder.transact -> boolean
        result = android.os.IBinder.transact(v1, v2, v0, v3, v2);
        android.os.Parcel.recycle(v0);
        return;
        v1 = exception;
        android.os.Parcel.recycle(v0);
        throw v1;
    }

}

// --- Inner/Anonymous class: IResultReceiver$Stub ---
// Decompiled from: Landroid/support/v4/os/IResultReceiver$Stub;
public abstract class IResultReceiver$Stub extends android.os.Binder implements android.support.v4.os.IResultReceiver {

    // --- Static Fields ---
    private static java.lang.String DESCRIPTOR;
    static final int TRANSACTION_send;

    static {
        v0 = "android.support.v4.os.IResultReceiver";
        android.support.v4.os.IResultReceiver$Stub.DESCRIPTOR = v0; // static java.lang.String
        return;
    }

    public void Stub() {
        v1 = this;
        v1 = /* new android.os.Binder(); */ android.os.Binder.<init>(v1);
        v0 = "android.support.v4.os.IResultReceiver";
        android.support.v4.os.IResultReceiver$Stub.attachInterface(v1, v1, v0);
        return;
    }

    public static android.support.v4.os.IResultReceiver asInterface(android.os.IBinder p0) {
        v2 = p0;
        if (v2 != null) goto L_000c;
        v0 = 0;
        return v0;
        v0 = "android.support.v4.os.IResultReceiver";
        // interface: android.os.IBinder.queryLocalInterface -> android.os.IInterface
        result = android.os.IBinder.queryLocalInterface(v2, v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        v1 = (v0 instanceof android.support.v4.os.IResultReceiver) ? 1 : 0;
        if (v1 == null) goto L_002e;
        v1 = v0;
        v1 = (android.support.v4.os.IResultReceiver) v0;
        return v1;
        v1 = new android.support.v4.os.IResultReceiver$Stub$Proxy();
        v1 = /* new android.support.v4.os.IResultReceiver$Stub$Proxy(v2); */ android.support.v4.os.IResultReceiver$Stub$Proxy.<init>(v1, v2);
        return v1;
    }

    public int getVisibility() {
        v0 = this;
        return v0;
    }

    public void onAttachedToWindow() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v0 = 1;
        v1 = "android.support.v4.os.IResultReceiver";
        switch (v4) { /* packed/sparse-switch */ }
        // super: android.os.Binder.onTransact -> boolean
        result = android.os.Binder.onTransact(v3, v4, v5, v6, v7);
        v0 = result;
        return v0;
        android.os.Parcel.writeString(v6, v1);
        return v0;
        android.os.Parcel.enforceInterface(v5, v1);
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v5);
        v1 = result;
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v5);
        v2 = result;
        if (v2 == null) goto L_0060;
        v2 = android.os.Bundle.CREATOR; // static android.os.Parcelable$Creator
        // interface: android.os.Parcelable$Creator.createFromParcel -> java.lang.Object
        result = android.os.Parcelable$Creator.createFromParcel(v2, v5);
        v2 = result;
        v2 = (android.os.Bundle) v0;
        goto L_0062;
        v2 = 0;
        android.support.v4.os.IResultReceiver$Stub.send(v3, v1, v2);
        return v0;
        v0 = v1;
        v4 = v5[v78];
        v0 = result;
        v0 = v0;
    }

}
