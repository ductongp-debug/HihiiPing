package android.support.v4.app;

// Decompiled from: Landroid/support/v4/app/INotificationSideChannel;
public interface INotificationSideChannel extends android.os.IInterface {


    public abstract void cancel(java.lang.String p0, int p1, java.lang.String p2);

    public abstract void cancelAll(java.lang.String p0);

    public abstract void notify(java.lang.String p0, int p1, java.lang.String p2, android.app.Notification p3);

}

// --- Inner/Anonymous class: INotificationSideChannel$Stub$Proxy ---
// Decompiled from: Landroid/support/v4/app/INotificationSideChannel$Stub$Proxy;
 class INotificationSideChannel$Stub$Proxy implements android.support.v4.app.INotificationSideChannel {


    // --- Instance Fields ---
    private android.os.IBinder mRemote;

     void Proxy(android.os.IBinder p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mRemote = v1; // android.os.IBinder
        return;
    }

    public void refreshDrawableState() {
        v1 = this;
        v0 = v1.mRemote; // android.os.IBinder
        return v0;
    }

    public void setBackgroundColor(int p0) {
        v5 = this;
        v6 = p0;
        v7 = v14;
        v8 = v15;
        // static: android.os.Parcel.obtain -> android.os.Parcel
        result = android.os.Parcel.obtain();
        v0 = result;
        v1 = "android.support.v4.app.INotificationSideChannel";
        android.os.Parcel.writeInterfaceToken(v0, v1);
        android.os.Parcel.writeString(v0, v6);
        android.os.Parcel.writeInt(v0, v7);
        android.os.Parcel.writeString(v0, v8);
        v1 = v5.mRemote; // android.os.IBinder
        v2 = 2;
        v3 = 0;
        v4 = 1;
        // interface: android.os.IBinder.transact -> boolean
        result = android.os.IBinder.transact(v1, v2, v0, v3, v4);
        android.os.Parcel.recycle(v0);
        return;
        v1 = exception;
        android.os.Parcel.recycle(v0);
        throw v1;
    }

    public void setBackgroundDrawable(android.graphics.drawable.Drawable p0) {
        v5 = this;
        v6 = p0;
        // static: android.os.Parcel.obtain -> android.os.Parcel
        result = android.os.Parcel.obtain();
        v0 = result;
        v1 = "android.support.v4.app.INotificationSideChannel";
        android.os.Parcel.writeInterfaceToken(v0, v1);
        android.os.Parcel.writeString(v0, v6);
        v1 = v5.mRemote; // android.os.IBinder
        v2 = 3;
        v3 = 0;
        v4 = 1;
        // interface: android.os.IBinder.transact -> boolean
        result = android.os.IBinder.transact(v1, v2, v0, v3, v4);
        android.os.Parcel.recycle(v0);
        return;
        v1 = exception;
        android.os.Parcel.recycle(v0);
        throw v1;
    }

    public void setBackgroundResource(int p0) {
        v1 = this;
        v0 = "android.support.v4.app.INotificationSideChannel";
        return v0;
    }

    public void setCustomSelectionActionModeCallback(android.view.ActionMode$Callback p0) {
        v4 = this;
        v5 = p0;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        // static: android.os.Parcel.obtain -> android.os.Parcel
        result = android.os.Parcel.obtain();
        v0 = result;
        v1 = "android.support.v4.app.INotificationSideChannel";
        android.os.Parcel.writeInterfaceToken(v0, v1);
        android.os.Parcel.writeString(v0, v5);
        android.os.Parcel.writeInt(v0, v6);
        android.os.Parcel.writeString(v0, v7);
        v1 = 0;
        v2 = 1;
        if (v8 == null) goto L_0050;
        android.os.Parcel.writeInt(v0, v2);
        android.app.Notification.writeToParcel(v8, v0, v1);
        goto L_0056;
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

// --- Inner/Anonymous class: INotificationSideChannel$Stub ---
// Decompiled from: Landroid/support/v4/app/INotificationSideChannel$Stub;
public abstract class INotificationSideChannel$Stub extends android.os.Binder implements android.support.v4.app.INotificationSideChannel {

    // --- Static Fields ---
    private static java.lang.String DESCRIPTOR;
    static final int TRANSACTION_cancel;
    static final int TRANSACTION_cancelAll;
    static final int TRANSACTION_notify;

    static {
        v0 = "android.support.v4.app.INotificationSideChannel";
        android.support.v4.app.INotificationSideChannel$Stub.DESCRIPTOR = v0; // static java.lang.String
        return;
    }

    public void Stub() {
        v1 = this;
        v1 = /* new android.os.Binder(); */ android.os.Binder.<init>(v1);
        v0 = "android.support.v4.app.INotificationSideChannel";
        android.support.v4.app.INotificationSideChannel$Stub.attachInterface(v1, v1, v0);
        return;
    }

    public static android.support.v4.app.INotificationSideChannel asInterface(android.os.IBinder p0) {
        v2 = p0;
        if (v2 != null) goto L_000c;
        v0 = 0;
        return v0;
        v0 = "android.support.v4.app.INotificationSideChannel";
        // interface: android.os.IBinder.queryLocalInterface -> android.os.IInterface
        result = android.os.IBinder.queryLocalInterface(v2, v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        v1 = (v0 instanceof android.support.v4.app.INotificationSideChannel) ? 1 : 0;
        if (v1 == null) goto L_002e;
        v1 = v0;
        v1 = (android.support.v4.app.INotificationSideChannel) v0;
        return v1;
        v1 = new android.support.v4.app.INotificationSideChannel$Stub$Proxy();
        v1 = /* new android.support.v4.app.INotificationSideChannel$Stub$Proxy(v2); */ android.support.v4.app.INotificationSideChannel$Stub$Proxy.<init>(v1, v2);
        return v1;
    }

    public void setPadding(int p0, int p1, int p2, int p3) {
        v0 = this;
        return v0;
    }

    public void setTextSize(int p0, float p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = v16;
        v9 = v17;
        v0 = 1;
        v1 = "android.support.v4.app.INotificationSideChannel";
        switch (v6) { /* packed/sparse-switch */ }
        // super: android.os.Binder.onTransact -> boolean
        result = android.os.Binder.onTransact(v5, v6, v7, v8, v9);
        v0 = result;
        return v0;
        android.os.Parcel.writeString(v8, v1);
        return v0;
        android.os.Parcel.enforceInterface(v7, v1);
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v7);
        v1 = result;
        android.support.v4.app.INotificationSideChannel$Stub.cancelAll(v5, v1);
        return v0;
        android.os.Parcel.enforceInterface(v7, v1);
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v7);
        v1 = result;
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v7);
        v2 = result;
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v7);
        v3 = result;
        android.support.v4.app.INotificationSideChannel$Stub.cancel(v5, v1, v2, v3);
        return v0;
        android.os.Parcel.enforceInterface(v7, v1);
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v7);
        v1 = result;
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v7);
        v2 = result;
        // virtual: android.os.Parcel.readString -> java.lang.String
        result = android.os.Parcel.readString(v7);
        v3 = result;
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v7);
        v4 = result;
        if (v4 == null) goto L_00ac;
        v4 = android.app.Notification.CREATOR; // static android.os.Parcelable$Creator
        // interface: android.os.Parcelable$Creator.createFromParcel -> java.lang.Object
        result = android.os.Parcelable$Creator.createFromParcel(v4, v7);
        v4 = result;
        v4 = (android.app.Notification) v0;
        goto L_00ae;
        v4 = 0;
        android.support.v4.app.INotificationSideChannel$Stub.notify(v5, v1, v2, v3, v4);
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v21574;
        v5[v42] = p1;
        v0 = 786432L;
        v0 = v0;
    }

}
