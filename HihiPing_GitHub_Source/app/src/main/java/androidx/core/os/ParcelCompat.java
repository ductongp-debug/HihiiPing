package androidx.core.os;

// Decompiled from: Landroidx/core/os/ParcelCompat;
public final class ParcelCompat {


    private void ParcelCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean readBoolean(android.os.Parcel p0) {
        v1 = p0;
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v1);
        v0 = result;
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public static void writeBoolean(android.os.Parcel p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        android.os.Parcel.writeInt(v0, v1);
        return;
    }

}
