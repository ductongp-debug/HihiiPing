package android.support.v4.os;

// Decompiled from: Landroid/support/v4/os/ResultReceiver;
public class ResultReceiver implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
    final android.os.Handler mHandler;
    final boolean mLocal;
     android.support.v4.os.IResultReceiver mReceiver;

    static {
        v0 = new android.support.v4.os.ResultReceiver$1();
        v0 = /* new android.support.v4.os.ResultReceiver$1(); */ android.support.v4.os.ResultReceiver$1.<init>(v0);
        android.support.v4.os.ResultReceiver.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    public void ResultReceiver(android.os.Handler p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 1;
        v1.mLocal = v0; // boolean
        v1.mHandler = v2; // android.os.Handler
        return;
    }

     void ResultReceiver(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mLocal = v0; // boolean
        v0 = 0;
        v1.mHandler = v0; // android.os.Handler
        // virtual: android.os.Parcel.readStrongBinder -> android.os.IBinder
        result = android.os.Parcel.readStrongBinder(v2);
        v0 = result;
        // static: android.support.v4.os.IResultReceiver$Stub.asInterface -> android.support.v4.os.IResultReceiver
        result = android.support.v4.os.IResultReceiver$Stub.asInterface(v0);
        v0 = result;
        v1.mReceiver = v0; // android.support.v4.os.IResultReceiver
        return;
    }

    public void setOnClickListener(android.view.View$OnClickListener p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    protected void setOnLongClickListener(android.view.View$OnLongClickListener p0) {
        v0 = this;
        v1 = p0;
        v2 = v8;
        return;
    }

    public void setOnTouchListener(android.view.View$OnTouchListener p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mLocal; // boolean
        if (v0 == null) goto L_0036;
        v0 = v2.mHandler; // android.os.Handler
        if (v0 == null) goto L_002e;
        v1 = new android.support.v4.os.ResultReceiver$MyRunnable();
        v1 = /* new android.support.v4.os.ResultReceiver$MyRunnable(v2, v3, v4); */ android.support.v4.os.ResultReceiver$MyRunnable.<init>(v1, v2, v3, v4);
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v0, v1);
        goto L_0034;
        android.support.v4.os.ResultReceiver.onReceiveResult(v2, v3, v4);
        return;
        v0 = v2.mReceiver; // android.support.v4.os.IResultReceiver
        if (v0 == null) goto L_0048;
        android.support.v4.os.IResultReceiver.send(v0, v3, v4);
        goto L_0048;
        v0 = exception;
        return;
    }

    public void setPadding(int p0, int p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        synchronized (v1) {
        v0 = v1.mReceiver; // android.support.v4.os.IResultReceiver
        if (v0 != null) goto L_0024;
        v0 = new android.support.v4.os.ResultReceiver$MyResultReceiver();
        v0 = /* new android.support.v4.os.ResultReceiver$MyResultReceiver(v1); */ android.support.v4.os.ResultReceiver$MyResultReceiver.<init>(v0, v1);
        v1.mReceiver = v0; // android.support.v4.os.IResultReceiver
        v0 = v1.mReceiver; // android.support.v4.os.IResultReceiver
        // interface: android.support.v4.os.IResultReceiver.asBinder -> android.os.IBinder
        result = android.support.v4.os.IResultReceiver.asBinder(v0);
        v0 = result;
        android.os.Parcel.writeStrongBinder(v2, v0);
        } // end synchronized v1
        return;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

}
